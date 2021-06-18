package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface CustomerMMAPIRepository {

    es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomerMaintenanceRequestResponse create(
            es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomerMaintenanceRequest customer);

    es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomerMaintenanceRequestResponse update(
            es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomerMaintenanceRequest customer);

    es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomerMaintenanceRequestResponse delete(
            es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomerMaintenanceRequest customer);

    es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomerMaintenanceRequestResponse find(
            es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomerMaintenanceRequest customer);
}
