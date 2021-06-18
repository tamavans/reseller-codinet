package es.gossan.telefonia.mm.reseller.app.services;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;

public interface LineRoamingService {

    void enableRoaming(Line line) throws RuleException, BusinessException;

    void disableRoaming(Line line) throws RuleException, BusinessException;
}
