package es.gossan.telefonia.mm.reseller.app.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bson.types.ObjectId;
import org.springframework.beans.BeanUtils;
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
import es.gossan.telefonia.mm.reseller.app.documents.PortLine;
import es.gossan.telefonia.mm.reseller.app.documents.SimCardType;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.documents.StatusMasMovil;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Promocion;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.PortingLineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.PromocionesMMService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@Service
public class LinePortServiceImpl implements LinePortService {

    private static final Logger LOGGER = LogManager.getLogger(LinePortServiceImpl.class);

    private static final int MAX_MSISDNS = 12;

    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private LineService lineService;
    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private PortingLineMMAPIService portingLineMMAPIService;
    @Autowired
    private PromocionesMMService promocionesMMService;

    private Line port2Line(PortLine portLine) {
        Line line = new Line();
        BeanUtils.copyProperties(portLine, line);
        return line;
    }

    private void setUpPortLine(PortLine line) throws RuleException {
        Optional<Customer> customer = customerService.findById(line.getCustomer().getId());
        line.setCustomer(customer.orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND))));
        line.setCustomerId(new ObjectId(line.getCustomer().getId()));

        line.setStatusLine(StatusLine.PORTABILITY);
        if (Boolean.TRUE.equals(line.getCustomerIsTitular())) {
            line.setTitular(line.getCustomer());
        }
        line.setCreateDate(new Date());

        try {
            List<Product> products = utilsLineMMAPIService.getProducts(line.getCustomer(), true);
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

    private void validatePortLine(PortLine line) throws RuleException {

        if (line == null) {
            // los datos del cliente son obligatorios
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_EMPTY));
        }

        if (line.getFromServiceProvider() == null) {
            // es obligatorio indicar el operador donante
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_FROM_SERVICE_EMPTY));
        }

        if (StringUtils.isBlank(line.getMsisdns())) {
            // es obligatorio indicar el telefono
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_MSISDN_EMPTY));
        }

        if (line.getMsisdns().length() > MAX_MSISDNS) {
            // es obligatorio indicar el telefono
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_MSISDN_EMPTY));
        }

        if (line.getSimCardType() == null) {
            // es obligatorio indicar Prepago
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_SIM_CARD_EMPTY));
        }

        if (StringUtils.isBlank(line.getIccid())) {
            // iccid es obligatorio
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_ICCID_EMPTY));
        }

        if (SimCardType.PRE_PAY.equals(line.getSimCardType()) && StringUtils.isBlank(line.getFromIccid())) {
            // from iccid obligatorio
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_ICCID_DONANTE_EMPTY));
        }

        if (line.getRequestDate() == null) {
            // es obligatorio idnicar la fecha de la solicitud
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_REQUEST_DATE_EMPTY));
        }

        if (StringUtils.isBlank(line.getProduct())) {
            // es obligatorio indicar la tarifa.
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_PRODUCT_EMPTY));
        }

        if (StringUtils.isBlank(line.getId())) {
            line.setId(null);
        }
    }

    public void portLine(PortLine line) throws RuleException, BusinessException {
        setUpPortLine(line);
        validatePortLine(line);
        String contract = portingLineMMAPIService.createPortLine(line);
        line.setContract(contract);
        lineService.save(port2Line(line));
    }

    public List<PortLine> findPortabilities(PortLine lineFilter) throws RuleException, BusinessException {

        List<PortLine> portList = null;

        List<Line> lines = lineService.find(Line.builder().contract(lineFilter.getContract()).msisdns(lineFilter.getMsisdns())
                .iccid(lineFilter.getIccid()).customer(lineFilter.getCustomer())
                .statusLine(lineFilter.getStatusLine() != null ? lineFilter.getStatusLine() : StatusLine.PORTABILITY).build());

        if (lines != null && !lines.isEmpty()) {
            portList = new ArrayList<PortLine>(lines.size());
            PortLine portItem = null;

            List<Product> products = utilsLineMMAPIService.getProducts(null, true);
            Map<String, String> mapProduct = products.stream().collect(Collectors.toMap(p -> p.getId(), p -> p.getName()));
            for (Line item : lines) {
                try {
                    portItem = portingLineMMAPIService.consultaDetallePortabilidad(item);
                    portItem.setId(item.getId());
                    portItem.setCustomer(item.getCustomer());
                    portItem.setProduct(mapProduct.getOrDefault(portItem.getProduct(), portItem.getProduct()));
                } catch (Exception ex) {
                    LOGGER.error(ex.getMessage(), ex);

                    portItem = new PortLine();
                    portItem.setId(item.getId());
                    portItem.setCustomer(item.getCustomer());
                    portItem.setMsisdns(item.getMsisdns());
                    portItem.setIccid(item.getIccid());
                    portItem.setContract(item.getContract());
                    portItem.setProduct(item.getProduct());
                    portItem.setStatusMasMovil(StatusMasMovil.builder().build());
                    portItem.setPortingDate(null);
                }
                portList.add(portItem);
            }
        }
        return portList;
    }

    private void validatePortCancel(Line line) throws RuleException, BusinessException {
        if (!line.getStatusLine().equals(StatusLine.PORTABILITY))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RULE_CANCEL_PORT));
    }

    public void cancelPortability(Line line) throws RuleException, BusinessException {
        Line selectedLine = lineService.findById(line.getId())
                .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND)));

        validatePortCancel(selectedLine);
        portingLineMMAPIService.cancelPortability(selectedLine);

        selectedLine.setStatusLine(StatusLine.PORTABILITY_REJECTED);
        lineService.save(selectedLine);
    }

    @Override
    @Scheduled(cron = "${app.reseller.schedule.lines.port.cron}")
    public void checkAllPort() throws BusinessException, RuleException {
        List<Line> newList = lineService.findAll(Example.of(Line.builder().statusLine(StatusLine.PORTABILITY).build()));
        if (newList != null && !newList.isEmpty()) {
            for (Line line : newList) {
                try {
                    checkStatusPortLine(line);
                } catch (Exception ex) {
                    LOGGER.error(ex.getMessage(), ex);
                }
            }
        }
    }

    @Override
    public boolean checkPortLine(Line line) throws BusinessException, RuleException {
        Optional<Line> entity = lineService.findByIdNoDomain(line.getId());
        if (entity.isPresent()) {
            return checkStatusPortLine(line);
        }
        return false;
    }

    private boolean checkStatusPortLine(Line line) throws RuleException, BusinessException {
        boolean isActive = false;
        recoveryCustomerProcess(line);
        PortLine portLine = portingLineMMAPIService.consultaDetallePortabilidad(line);
        if (portLine != null && portLine.getStatusMasMovil() != null) {
            if (Constantes.MasMovilStatusLine.PORTABILITY_ACCEPTED.equalsIgnoreCase(portLine.getStatusMasMovil().getPhaseId())) {
                line.setStatusLine(StatusLine.ACTIVE);
                line.setUpdateDate(new Date());
                lineService.save(line);
                isActive = true;
                activatePromocion(line);
            } else {
                if (Constantes.MasMovilStatusLine.PORTABILITY_REJECTED.equalsIgnoreCase(portLine.getStatusMasMovil().getPhaseId())) {
                    // Nos piden mirar sólo E para cancelar.
                    // List<PortLine> listPort = portingLineMMAPIService.consultaPortabilidades(portLine);
                    // if (listPort != null && listPort.isEmpty()) {
                    // portLine = listPort.get(0);
                    // if ("RL".equalsIgnoreCase(portLine.getStatusMasMovil().getSubState())
                    // || "PL".equalsIgnoreCase(portLine.getStatusMasMovil().getSubState())
                    // || "NL".equalsIgnoreCase(portLine.getStatusMasMovil().getSubState())
                    // || "ABOR".equalsIgnoreCase(portLine.getStatusMasMovil().getSubStateId())
                    // || "FORMA".equalsIgnoreCase(portLine.getStatusMasMovil().getSubStateId())) {
                    line.setStatusLine(StatusLine.PORTABILITY_REJECTED);
                    line.setUpdateDate(new Date());
                    lineService.save(line);
                    // }
                    // }
                }
            }

        }
        return isActive;
    }

    private void activatePromocion(Line line) {
        promocionesMMService.addPromo(Promocion.builder().line(line).build());
    }

    private void recoveryCustomerProcess(Line line) throws BusinessException, RuleException {
        line.setCustomer(customerService.findByIdNoDomain(line.getCustomerId().toString())
                .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND))));
    }

}
