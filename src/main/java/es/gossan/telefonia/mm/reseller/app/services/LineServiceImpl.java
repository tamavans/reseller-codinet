package es.gossan.telefonia.mm.reseller.app.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.QueryLine;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.repositories.LineRepository;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthenticationService;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthoritiesEnum;
import es.gossan.telefonia.mm.reseller.app.services.security.DomainService;

@Service
public class LineServiceImpl implements LineService {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private LineRepository lineRepository;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private DomainService domainService;

    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;

    @Autowired
    private AuthenticationService authenticationService;

    @Autowired
    private MessagesUtils messagesUtils;

    @Override
    public Line save(Line line) throws RuleException, BusinessException {
        return lineRepository.save(line);
    }

    @Override
    public List<Line> findAll(Example<Line> line) throws RuleException, BusinessException {
        return lineRepository.findAll(line);
    }

    @Override
    public Optional<Line> findById(String id) throws RuleException, BusinessException {
        if (StringUtils.isBlank(id)) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        }

        Optional<Line> line = lineRepository.findById(id);
        if (line.isPresent()) {
            line.get().setCustomer(customerService.findById(line.get().getCustomerId().toString())
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND))));
            return line;
        }

        return Optional.empty();
    }

    @Override
    public Optional<Line> findByIdNoDomain(String id) throws RuleException, BusinessException {
        if (StringUtils.isBlank(id)) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        }

        Optional<Line> line = lineRepository.findById(id);
        if (line.isPresent()) {
            line.get().setCustomer(customerService.findByIdNoDomain(line.get().getCustomerId().toString())
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND))));
            return line;
        }

        return Optional.empty();
    }

    @Override
    public List<Line> find(Line line, boolean productIdToLabel) throws RuleException, BusinessException {

        Criteria customerCriteria = null;
        if (!authenticationService.hasPermission(AuthoritiesEnum.ADMIN)) {
            Domain domain = authenticationService.domain()
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_VOLVER_INICIAR_SESION)));
            customerCriteria = Criteria.where("listCustomer.domain.$id").is(new ObjectId(domain.getId()));
        } else {
            List<ObjectId> all = new ArrayList<>();
            for (Domain domain : domainService.findAll()) {
                all.add(new ObjectId(domain.getId()));
            }
            customerCriteria = Criteria.where("listCustomer.domain.$id").in(all);
        }
        if (line.getCustomer() != null) {
            if (!StringUtils.isBlank(line.getCustomer().getName())) {
                customerCriteria.and("listCustomer.name").regex(line.getCustomer().getName() + "*", "i");
            }
            if (!StringUtils.isBlank(line.getCustomer().getSurname())) {
                customerCriteria.and("listCustomer.surname").regex(line.getCustomer().getSurname() + "*", "i");
            }
            if (!StringUtils.isBlank(line.getCustomer().getSecondSurname())) {
                customerCriteria.and("listCustomer.secondSurname").regex(line.getCustomer().getSecondSurname() + "*", "i");
            }
            if (!StringUtils.isBlank(line.getCustomer().getFiscalId())) {
                customerCriteria.and("listCustomer.fiscalId").regex(line.getCustomer().getFiscalId() + "*", "i");
            }
            if (!StringUtils.isBlank(line.getCustomer().getId())) {
                customerCriteria.and("customerId").is(new ObjectId(line.getCustomer().getId()));
            }
        }

        if (!StringUtils.isBlank(line.getIccid())) {
            customerCriteria.and("iccid").regex(line.getIccid() + "*", "i");
        }

        if (!StringUtils.isBlank(line.getMsisdns())) {
            customerCriteria.and("msisdns").regex(line.getMsisdns() + "*", "i");
        }

        if (line.getStatusLine() != null) {
            customerCriteria.and("statusLine").is(line.getStatusLine().name());
        }

        List<QueryLine> queryLines = mongoTemplate.aggregate(Aggregation.newAggregation(
                LookupOperation.newLookup().from("customer").localField("customerId").foreignField("_id").as("listCustomer"),
                Aggregation.match(customerCriteria)), "line", QueryLine.class).getMappedResults();
        if (queryLines != null) {

            return queryLines.stream().map(item -> {
                Line l = item.toLine();

                if (productIdToLabel)
                    l.setProduct(utilsLineMMAPIService.productLabel(l.getProduct()));

                return l;
            }).collect(Collectors.toList());
        }
        return null;
    }

    @Override
    public List<Line> findAvailable(Line line, boolean productIdToLabel) throws RuleException, BusinessException {
        Criteria customerCriteria = null;
        if (!authenticationService.hasPermission(AuthoritiesEnum.ADMIN)) {
            Domain domain = authenticationService.domain()
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_VOLVER_INICIAR_SESION)));
            customerCriteria = Criteria.where("listCustomer.domain.$id").is(new ObjectId(domain.getId()));
        } else {
            List<ObjectId> all = new ArrayList<>();
            for (Domain domain : domainService.findAll()) {
                all.add(new ObjectId(domain.getId()));
            }
            customerCriteria = Criteria.where("listCustomer.domain.$id").in(all);
        }
        if (line.getCustomer() != null) {
            if (!StringUtils.isBlank(line.getCustomer().getFiscalId())) {
                customerCriteria.and("listCustomer.fiscalId").regex(line.getCustomer().getFiscalId() + "*", "i");
            }
            if (!StringUtils.isBlank(line.getCustomer().getId())) {
                customerCriteria.and("customerId").is(new ObjectId(line.getCustomer().getId()));
            }
        }

        if (!StringUtils.isBlank(line.getIccid())) {
            customerCriteria.and("iccid").regex(line.getIccid() + "*", "i");
        }

        if (!StringUtils.isBlank(line.getMsisdns())) {
            customerCriteria.and("msisdns").regex(line.getMsisdns() + "*", "i");
        }

        customerCriteria.and("statusLine").in(StatusLine.ACTIVE.name(), StatusLine.BLOCK.name(), StatusLine.CHANGE_ICCID.name(),
                StatusLine.NEW.name(), StatusLine.PORTABILITY.name());

        List<QueryLine> queryLines = mongoTemplate.aggregate(Aggregation.newAggregation(
                LookupOperation.newLookup().from("customer").localField("customerId").foreignField("_id").as("listCustomer"),
                Aggregation.match(customerCriteria)), "line", QueryLine.class).getMappedResults();
        if (queryLines != null)
            return queryLines.stream().map(item -> {
                Line l = item.toLine();

                if (productIdToLabel)
                    l.setProduct(utilsLineMMAPIService.productLabel(l.getProduct()));

                return l;
            }).collect(Collectors.toList());
        return null;
    }

    @Override
    public List<Line> findActiveOrLastStatus(Line line) throws RuleException, BusinessException {
        List<Line> returnList = new ArrayList<>();
        List<Line> allLineList = find(line);

        for (Line allLineIt : allLineList) {

            // Busco si existe la línea en la lista de retorno
            int index = 0;
            boolean found = false;

            // Hay líneas que tienen el Msisdns a null
            if (allLineIt.getMsisdns() != null) {
                while (!found && index < returnList.size()) {
                    if (returnList.get(index).getMsisdns() != null) {
                        if (returnList.get(index).getMsisdns().equals(allLineIt.getMsisdns())) {
                            found = true;
                        } else {
                            index++;
                        }
                    } else {
                        index++;
                    }
                }
            }

            if (found) {
                // Si la línea que estamos tratando está activa, elimino la encontrada y añado la activa
                if (allLineIt.getStatusLine().equals(StatusLine.ACTIVE)) {
                    returnList.remove(index);
                    returnList.add(allLineIt);
                } else {
                    // Si la línea que estamos tratando está creada después de la existente en la lista de retorno, elimino la encontrada y añado la
                    // activa
                    if (allLineIt.getCreateDate().compareTo(returnList.get(index).getCreateDate()) > 0) {
                        returnList.remove(index);
                        returnList.add(allLineIt);
                    }
                }
            } else {
                returnList.add(allLineIt);
            }
        }

        return returnList;
    }

    @Override
    public List<Line> find(Line line) throws RuleException, BusinessException {
        return find(line, true);
    }

    @Override
    public List<Line> findAvailable(Line line) throws RuleException, BusinessException {
        return findAvailable(line, true);
    }
}
