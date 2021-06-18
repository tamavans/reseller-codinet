package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("customerMMAPIRepository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class CustomerMMAPIRepositoryImpl implements CustomerMMAPIRepository {

    private static final String CUSTOMER_SERVICE_NAME = "/cableCustomers";

    private es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomersPort createCustomer;
    private es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomersPort updateCustomer;
    private es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomersPort deleteCustomer;
    private es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomersPort findCustomer;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    // static {
    // System.setProperty("com.sun.xml.ws.transport.http.client.HttpTransportPipe.dump", "true");
    // System.setProperty("com.sun.xml.ws.transport.http.HttpAdapter.dump", "true");
    // System.setProperty("com.sun.xml.internal.ws.transport.http.client.HttpTransportPipe.dump", "true");
    // System.setProperty("com.sun.xml.internal.ws.transport.http.HttpAdapter.dump", "true");
    // }

    public es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomerMaintenanceRequestResponse create(
            es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomerMaintenanceRequest customer) {
        if (createCustomer == null) {
            createCustomer = new es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomers().getCableCustomersSoapService();
            BindingProvider bindingProvider = (BindingProvider) createCustomer;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + CUSTOMER_SERVICE_NAME);
        }
        return createCustomer.cableCustomerMaintenance(customer);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomerMaintenanceRequestResponse update(
            es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomerMaintenanceRequest customer) {
        if (updateCustomer == null) {
            updateCustomer = new es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomers().getCableCustomersSoapService();
            BindingProvider bindingProvider = (BindingProvider) updateCustomer;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + CUSTOMER_SERVICE_NAME);
        }
        return updateCustomer.cableCustomerMaintenance(customer);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomerMaintenanceRequestResponse delete(
            es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomerMaintenanceRequest customer) {
        if (deleteCustomer == null) {
            deleteCustomer = new es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomers().getCableCustomersSoapService();
            BindingProvider bindingProvider = (BindingProvider) deleteCustomer;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + CUSTOMER_SERVICE_NAME);
        }
        return deleteCustomer.cableCustomerMaintenance(customer);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomerMaintenanceRequestResponse find(
            es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomerMaintenanceRequest customer) {
        if (findCustomer == null) {
            findCustomer = new es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomers().getCableCustomersSoapService();
            BindingProvider bindingProvider = (BindingProvider) findCustomer;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + CUSTOMER_SERVICE_NAME);
        }
        return findCustomer.cableCustomerMaintenance(customer);
    }
}
