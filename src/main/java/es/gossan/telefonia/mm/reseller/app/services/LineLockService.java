package es.gossan.telefonia.mm.reseller.app.services;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;

public interface LineLockService {

    void callBaringLock(Line line) throws RuleException, BusinessException;

    void hotLineLock(Line line) throws RuleException, BusinessException;

    void fraudLock(Line line) throws RuleException, BusinessException;

    void theftLock(Line line) throws RuleException, BusinessException;

    void unLock(Line line) throws RuleException, BusinessException;
}
