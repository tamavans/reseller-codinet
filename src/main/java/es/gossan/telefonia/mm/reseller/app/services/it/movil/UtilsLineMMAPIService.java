package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.List;
import java.util.Optional;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;

public interface UtilsLineMMAPIService {

    String productLabel(String productId);

    List<Product> getProducts(Customer customer, boolean portabilidad) throws BusinessException, RuleException;

    List<Product> getProductsVisible(Customer customer, boolean portabilidad, Optional<Product> activeProduct)
            throws BusinessException, RuleException;
}
