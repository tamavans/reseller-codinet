package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.Date;
import java.util.List;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ConsultaConsumo;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidReason;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidStatus;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Risk;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.RiskAction;

public interface LineMMAPIService {

    void createLineDTO(Line line) throws BusinessException, RuleException;

    void bajaLineDTO(Line line) throws BusinessException, RuleException;

    void updateLineDTO(Line line, Date changeDate) throws BusinessException, RuleException;

    List<MasMovilLine> findLineDTO(Line line) throws BusinessException, RuleException;

    void roamingServices(Line line, Boolean action) throws BusinessException, RuleException;

    void updateLineState(Line line, StatusLineAction action) throws BusinessException, RuleException;

    void changeSim(Line line, IccidReason reason) throws BusinessException, RuleException;

    IccidStatus statusChangeSim(Line line) throws BusinessException, RuleException;

    List<Risk> queryRisk(Line line) throws BusinessException, RuleException;

    void changeRisk(Line line, RiskAction action, String amount) throws BusinessException, RuleException;

    ConsultaConsumo consumption(Line line) throws BusinessException, RuleException;
}