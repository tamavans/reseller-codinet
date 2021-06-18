package es.gossan.telefonia.mm.reseller.app.services;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Risk;

public interface LineRiskService {

    Risk getRiskLine(Line line) throws BusinessException, RuleException;

    void updateRiskLineMargin(Line line, Risk risk) throws BusinessException, RuleException;

    void updateRiskLineIncrease(Line line, Risk risk) throws BusinessException, RuleException;

    void updateRiskLineFlags(Line line, Risk risk) throws BusinessException, RuleException;
}
