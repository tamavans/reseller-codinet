package es.gossan.telefonia.mm.reseller.app.services;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidReason;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidStatus;

public interface LineSIMService {
    void changeSIM(Line line, IccidReason reason) throws BusinessException, RuleException;

    IccidStatus checkStatusChangeSIM(Line line) throws BusinessException, RuleException;

}
