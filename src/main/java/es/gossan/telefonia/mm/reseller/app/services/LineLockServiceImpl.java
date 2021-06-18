package es.gossan.telefonia.mm.reseller.app.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.StatusLineAction;

@Service
public class LineLockServiceImpl implements LineLockService {

    @Autowired
    private MessagesUtils messagesUtils;

    @Autowired
    private LineMMAPIService lineMMAPIService;

    @Autowired
    private LineService lineService;

    private Line setupLock(Line line, StatusLineAction lockDetail) throws RuleException, BusinessException {
        Optional<Line> entity = lineService.findById(line.getId());
        if (!entity.isPresent())
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        entity.get().setStatusLine(StatusLine.BLOCK);
        entity.get().setStatusDetail(lockDetail);
        return entity.get();
    }

    @Override
    public void callBaringLock(Line line) throws RuleException, BusinessException {
        Line entity = setupLock(line, StatusLineAction.CALL_BARING);
        lineMMAPIService.updateLineState(entity, entity.getStatusDetail());
        lineService.save(entity);
    }

    @Override
    public void hotLineLock(Line line) throws RuleException, BusinessException {
        Line entity = setupLock(line, StatusLineAction.HOT_LINE);
        lineMMAPIService.updateLineState(entity, entity.getStatusDetail());
        lineService.save(entity);
    }

    @Override
    public void fraudLock(Line line) throws RuleException, BusinessException {
        Line entity = setupLock(line, StatusLineAction.FRAUDE);
        lineMMAPIService.updateLineState(entity, entity.getStatusDetail());
        lineService.save(entity);
    }

    @Override
    public void theftLock(Line line) throws RuleException, BusinessException {
        Line entity = setupLock(line, StatusLineAction.HURTO);
        lineMMAPIService.updateLineState(entity, entity.getStatusDetail());
        lineService.save(entity);
    }

    private Line setupUnLock(Line line) throws RuleException, BusinessException {
        Optional<Line> entity = lineService.findById(line.getId());
        if (!entity.isPresent())
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        entity.get().setStatusLine(StatusLine.ACTIVE);
        entity.get().setStatusDetail(null);
        return entity.get();
    }

    @Override
    public void unLock(Line line) throws RuleException, BusinessException {
        Line entity = setupUnLock(line);
        lineMMAPIService.updateLineState(entity, StatusLineAction.DESBLOQUEO);
        lineService.save(entity);
    }
}
