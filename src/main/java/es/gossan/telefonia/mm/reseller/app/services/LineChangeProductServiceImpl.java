package es.gossan.telefonia.mm.reseller.app.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@Service
public class LineChangeProductServiceImpl implements LineChangeProductService {

    private static final Logger LOGGER = LogManager.getLogger(LineChangeProductServiceImpl.class);

    @Autowired
    private LineService lineService;
    @Autowired
    private LineMMAPIService lineMMAPIService;
    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;
    @Autowired
    private MessagesUtils messagesUtils;

    private Line setUpEditLine(Line line) throws BusinessException, RuleException {
        Optional<Line> entity = lineService.findById(line.getId());
        if (!entity.isPresent()) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        }
        entity.get().setBonos(line.getBonos());
        entity.get().setProduct(line.getProduct());
        entity.get().setUpdateDate(line.getChangeProductDate());
        entity.get().setShareBonus(line.getShareBonus());

        try {
            List<Product> products = utilsLineMMAPIService.getProducts(line.getCustomer(), false);
            products.stream().filter(p -> p.getId().equalsIgnoreCase(line.getProduct())).forEach(p -> {
                if (entity.get().getBonos() == null) {
                    entity.get().setBonos(new ArrayList<>());
                }
                if (p.getDefaults() != null && !p.getDefaults().isEmpty())
                    p.getDefaults().parallelStream().forEach(b -> entity.get().getBonos().add(b));
            });
        } catch (BusinessException e) {
            LOGGER.error(e.getMessage(), e);
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCES_NOT_DATA));
        }
        return entity.get();
    }

    @Override
    public void update(Line line) throws RuleException, BusinessException {
        Line entity = setUpEditLine(line);
        lineMMAPIService.updateLineDTO(entity, entity.getUpdateDate());
        lineService.save(entity);
    }
}
