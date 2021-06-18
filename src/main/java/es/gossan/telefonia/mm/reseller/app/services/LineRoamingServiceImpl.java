package es.gossan.telefonia.mm.reseller.app.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;

@Service
public class LineRoamingServiceImpl implements LineRoamingService {

    @Autowired
    private LineMMAPIService lineMMAPIService;

    @Autowired
    private LineService lineService;

    @Autowired
    private MessagesUtils messagesUtils;

    private Line setupEnableRoaming(Line line, boolean active) throws RuleException, BusinessException {
        Optional<Line> entity = lineService.findById(line.getId());
        if (!entity.isPresent())
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        entity.get().setRoamingActive(active);
        return entity.get();
    }

    @Override
    public void enableRoaming(Line line) throws RuleException, BusinessException {
        line = setupEnableRoaming(line, Boolean.TRUE);
        lineMMAPIService.roamingServices(line, Boolean.TRUE);
        lineService.save(line);
        List<MasMovilLine> masMovilLines = lineMMAPIService.findLineDTO(line);
        if (masMovilLines != null && masMovilLines.size() == 1) {
            System.out.println(masMovilLines.get(0).getStatus());
        }
    }

    @Override
    public void disableRoaming(Line line) throws RuleException, BusinessException {
        line = setupEnableRoaming(line, Boolean.FALSE);
        lineMMAPIService.roamingServices(line, Boolean.FALSE);
        lineService.save(line);
        List<MasMovilLine> masMovilLines = lineMMAPIService.findLineDTO(line);
        if (masMovilLines != null && masMovilLines.size() == 1) {
            System.out.println(masMovilLines.get(0).getStatus());
        }
    }
}
