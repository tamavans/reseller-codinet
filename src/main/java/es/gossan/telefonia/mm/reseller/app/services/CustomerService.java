package es.gossan.telefonia.mm.reseller.app.services;

import java.util.List;
import java.util.Optional;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;

public interface CustomerService {

    List<String> tiposDocumentoFiscal();

    Optional<Customer> findById(String id) throws RuleException;

    Optional<Customer> findByRefNoDomain(String ref) throws RuleException;

    Optional<Customer> findByIdNoDomain(String id) throws RuleException;

    List<Customer> find(Customer customer) throws RuleException;

    void save(Customer customer) throws BusinessException, RuleException;

    void delete(Customer customer) throws BusinessException, RuleException;

}
