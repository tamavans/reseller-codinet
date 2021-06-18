package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;

public interface CustomerMMAPIService {

    public Customer create(Customer customer) throws BusinessException, RuleException;

    List<Customer> find(Customer customer) throws BusinessException, RuleException;

    void update(Customer customer) throws BusinessException, RuleException;

    void delete(Customer customer) throws BusinessException, RuleException;
}
