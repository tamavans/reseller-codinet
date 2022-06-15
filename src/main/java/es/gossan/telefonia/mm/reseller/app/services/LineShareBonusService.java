package es.gossan.telefonia.mm.reseller.app.services;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.Item;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;

public interface LineShareBonusService {

    List<Bono> availableUniqueBonusLine(Line line) throws RuleException, BusinessException;

    List<Bono> availableUniqueBonusCustomer(Customer customer, String shareProduct) throws RuleException, BusinessException;

    List<Bono> findAll(String shareProduct);

    List<Item> findAllProfile(String shareProduct);

    List<Bono> findVisible(String shareProduct);
}
