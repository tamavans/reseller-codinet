package es.gossan.telefonia.mm.reseller.app.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Promocion;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.PromocionesMMService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@Service
public class LineNewServiceImpl implements LineNewService {

    private static final Logger LOGGER = LogManager.getLogger(LineServiceImpl.class);

    @Autowired
    private CustomerService customerService;

    @Autowired
    private LineMMAPIService lineMMAPIService;

    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;

    @Autowired
    private PromocionesMMService promocionesMMService;

    @Autowired
    private LineService lineService;

    @Autowired
    private MessagesUtils messagesUtils;

    private void setUpLine(Line line) throws RuleException {
        Optional<Customer> customer = customerService.findById(line.getCustomer().getId());
        line.setCustomer(customer.orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND))));
        line.setCustomerId(new ObjectId(line.getCustomer().getId()));
        line.setStatusLine(StatusLine.NEW);
        line.setCreateDate(new Date());

    }

    private void validateLine(Line line) throws RuleException {

        if (line == null) {
            // los datos del cliente son obligatorios
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_EMPTY));
        }

        if (StringUtils.isBlank(line.getIccid())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_ICCID_EMPTY));
        }

        if (StringUtils.isBlank(line.getProduct())) {
            // es obligatorio indicar la tarifa.
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_PRODUCT_EMPTY));
        }

        if (StringUtils.isBlank(line.getId())) {
            line.setId(null);
        }

        try {
            List<Product> products = utilsLineMMAPIService.getProducts(line.getCustomer(), false);
            products.stream().filter(p -> p.getId().equalsIgnoreCase(line.getProduct())).forEach(p -> {
                if (line.getBonos() == null) {
                    line.setBonos(new ArrayList<>());
                }
                if (p.getDefaults() != null && !p.getDefaults().isEmpty())
                    p.getDefaults().parallelStream().forEach(b -> line.getBonos().add(b));
            });
        } catch (BusinessException e) {
            LOGGER.error(e.getMessage(), e);
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCES_NOT_DATA));
        }
    }

    @Override
    public void createLine(Line line) throws RuleException, BusinessException {
        setUpLine(line);
        validateLine(line);
        lineMMAPIService.createLineDTO(line);
        lineService.save(line);
    }

    @Override
    @Scheduled(fixedDelayString = "${app.reseller.schedule.lines.new.fixdelay}", initialDelay = 60_000)
    public void checkAllLinea() throws BusinessException, RuleException {
        List<Line> newList = lineService.findAll(Example.of(Line.builder().statusLine(StatusLine.NEW).build()));
        if (newList != null && !newList.isEmpty()) {
            for (Line line : newList) {
                try {
                    checkStatusNewLine(line);
                } catch (Exception ex) {
                    LOGGER.error(ex.getMessage(), ex);
                }
            }
        }
    }

    @Override
    public boolean checkNewLine(Line line) throws BusinessException, RuleException {
        Optional<Line> entity = lineService.findByIdNoDomain(line.getId());
        if (entity.isPresent()) {
            return checkStatusNewLine(line);
        }
        return false;
    }

    private boolean checkStatusNewLine(Line line) throws RuleException, BusinessException {
        boolean isActive = false;
        recoveryCustomerProcess(line);
        List<MasMovilLine> masMovilLines = lineMMAPIService.findLineDTO(line);
        if (masMovilLines != null && masMovilLines.size() == 1) {
            MasMovilLine mmline = masMovilLines.get(0);
            if (Constantes.MasMovilStatusLine.ACTIVE.equalsIgnoreCase(mmline.getStatus())) {
                line.setStatusLine(StatusLine.ACTIVE);
                line.setMsisdns(mmline.getMsisdns());
                line.setUpdateDate(new Date());
                lineService.save(line);
                isActive = true;
                activatePromocion(line);
            }

        }
        return isActive;
    }

    private void recoveryCustomerProcess(Line line) throws BusinessException, RuleException {
        line.setCustomer(customerService.findByIdNoDomain(line.getCustomerId().toString())
                .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND))));
    }

    private void activatePromocion(Line line) {
        promocionesMMService.addPromo(Promocion.builder().line(line).build());
    }

}
