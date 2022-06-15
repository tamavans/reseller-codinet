package es.gossan.telefonia.mm.reseller.app.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.dto.Item;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.BonosCompartidosMMService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;

@Service
public class LineShareBonusServiceImpl implements LineShareBonusService {

    // número máximo de líneas que pueden compartir un bono.
    private static final int MAX_HITS = 3;
    private static final Logger LOGGER = LogManager.getLogger(LineShareBonusServiceImpl.class);

    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private LineService lineService;
    @Autowired
    private LineMMAPIService lineMMAPIService;
    @Autowired
    private BonosCompartidosMMService bonosCompartidosMMService;

    @Override
    public List<Bono> availableUniqueBonusCustomer(Customer customer, String shareProduct) throws RuleException, BusinessException {

        Map<String, Bono> bonosCompartidos = new HashMap<>();
        Map<String, Integer> enUso = new HashMap<>();

        Map<String, String> mapBonoNames = new HashMap<>();
        List<Bono> tempCacheBonoCompartido = bonosCompartidosMMService.findAll(shareProduct);
        if (tempCacheBonoCompartido != null && !tempCacheBonoCompartido.isEmpty()) {
            mapBonoNames = tempCacheBonoCompartido.stream().collect(Collectors.toMap(bonoKey -> bonoKey.getId(), bonoValue -> bonoValue.getName()));
        }

        List<Line> list = lineService.findAvailable(Line.builder().customer(Customer.builder().id(customer.getId()).build()).build(), false);
        if (list != null && !list.isEmpty()) {
            for (Line item : list) {
                if (item.getShareBonus() != null && !StringUtils.isBlank(item.getShareBonus().getIdBonusShare())
                        && StringUtils.equals(item.getProduct(), shareProduct)) {
                    if (!bonosCompartidos.containsKey(item.getShareBonus().getIdBonusShare())) {
                        bonosCompartidos.put(item.getShareBonus().getIdBonusShare(),
                                Bono.builder().id(item.getShareBonus().getId()).idBonusShare(item.getShareBonus().getIdBonusShare())
                                        .name(new StringBuilder()
                                                .append(mapBonoNames.getOrDefault(item.getShareBonus().getId(), item.getShareBonus().getId()))
                                                .append(" ").append(item.getMsisdns()).toString())
                                        .build());
                    }
                    enUso.put(item.getShareBonus().getIdBonusShare(), enUso.getOrDefault(item.getShareBonus().getIdBonusShare(), 0) + 1);
                }
            }
        }
        return bonosCompartidos.entrySet().parallelStream().filter(filtro -> enUso.getOrDefault(filtro.getKey(), 0) <= MAX_HITS)
                .map(item -> item.getValue()).sorted((bono1, bono2) -> {
                    if (bono1 == bono2)
                        return 0;
                    if (bono1.getName() == bono2.getName())
                        return 0;
                    return bono1.getName().compareTo(bono2.getName());
                }).collect(Collectors.toList());
    }

    @Override
    public List<Bono> availableUniqueBonusLine(Line line) throws RuleException, BusinessException {

        Map<String, Bono> bonosCompartidos = new HashMap<>();
        Map<String, Integer> enUso = new HashMap<>();

        if (line.getCustomer() == null || line.getCustomer().getId() == null) {
            line = lineService.findById(line.getId())
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND)));
        }
        List<Bono> bonos = null;
        List<MasMovilLine> mmLine = null;
        List<Line> list = lineService.findAvailable(Line.builder().customer(Customer.builder().id(line.getCustomer().getId()).build()).build());
        if (list != null && !list.isEmpty()) {
            for (Line item : list) {
                try {
                    mmLine = lineMMAPIService.findLineDTO(item);
                    if (mmLine != null && !mmLine.isEmpty()) {
                        bonos = mmLine.get(0).getBonos();
                        if (bonos != null && !bonos.isEmpty()) {
                            bonos.stream().filter(filtro -> !StringUtils.isBlank(filtro.getIdBonusShare())).forEach(b -> {
                                bonosCompartidos.putIfAbsent(b.getIdBonusShare(), b);
                                enUso.put(b.getIdBonusShare(), enUso.getOrDefault(b.getIdBonusShare(), 0) + 1);
                            });
                        }
                    }
                } catch (Exception ex) {
                    LOGGER.error(ex.getMessage(), ex);
                }
            }
        }
        return bonosCompartidos.entrySet().parallelStream().filter(filtro -> enUso.getOrDefault(filtro.getKey(), 0) < MAX_HITS)
                .map(item -> item.getValue()).collect(Collectors.toList());
    }

    @Override
    public List<Bono> findAll(String shareProduct) {
        return bonosCompartidosMMService.findAll(shareProduct);
    }

    @Override
    public List<Item> findAllProfile(String shareProduct) {
        return bonosCompartidosMMService.findAllProfile(shareProduct);
    }

    @Override
    public List<Bono> findVisible(String shareProduct) {
        return bonosCompartidosMMService.findVisible(shareProduct);
    }
}
