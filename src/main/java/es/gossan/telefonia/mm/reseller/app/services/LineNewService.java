package es.gossan.telefonia.mm.reseller.app.services;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;

public interface LineNewService {
    void createLine(Line line) throws RuleException, BusinessException;

    boolean checkNewLine(Line line) throws BusinessException, RuleException;

    void checkAllLinea() throws BusinessException, RuleException;
}
