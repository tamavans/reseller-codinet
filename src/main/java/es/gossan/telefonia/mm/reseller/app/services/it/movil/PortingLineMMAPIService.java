package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.PortLine;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Operator;

public interface PortingLineMMAPIService {

    List<Operator> getOperators(Customer customer) throws BusinessException, RuleException;

    String createPortLine(PortLine line) throws BusinessException, RuleException;

    List<PortLine> consultaPortabilidades(PortLine linea) throws BusinessException, RuleException;

    PortLine consultaDetallePortabilidad(Line line) throws BusinessException, RuleException;

    void cancelPortability(Line line) throws BusinessException, RuleException;
}
