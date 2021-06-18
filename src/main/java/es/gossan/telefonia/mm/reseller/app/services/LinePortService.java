package es.gossan.telefonia.mm.reseller.app.services;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.PortLine;

public interface LinePortService {

    void portLine(PortLine line) throws RuleException, BusinessException;

    List<PortLine> findPortabilities(PortLine lineFilter) throws RuleException, BusinessException;

    void checkAllPort() throws BusinessException, RuleException;

    boolean checkPortLine(Line line) throws BusinessException, RuleException;

    void cancelPortability(Line line) throws RuleException, BusinessException;

}
