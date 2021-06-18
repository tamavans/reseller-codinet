package es.gossan.telefonia.mm.reseller.app.services;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;

public interface LineChangeProductService {

    void update(Line line) throws RuleException, BusinessException;

}
