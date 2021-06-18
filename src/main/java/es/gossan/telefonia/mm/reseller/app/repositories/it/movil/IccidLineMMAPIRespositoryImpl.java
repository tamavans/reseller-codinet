package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("iccidLineMMAPIRespository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class IccidLineMMAPIRespositoryImpl implements IccidLineMMAPIRespository {

    private final String SERVICE = "/cableIccid";

    private es.gossan.telefonia.mm.reseller.it.movil.iccid_change.CableIccidPort changeService = null;
    private es.gossan.telefonia.mm.reseller.it.movil.iccid_find.CableIccidPort findService = null;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    @Override
    public es.gossan.telefonia.mm.reseller.it.movil.iccid_change.IccidMaintenanceRequestResponse changeIccid(
            es.gossan.telefonia.mm.reseller.it.movil.iccid_change.IccidMaintenanceRequest request) {
        if (changeService == null) {
            changeService = new es.gossan.telefonia.mm.reseller.it.movil.iccid_change.CableIccid().getCableIccidSoapService();
            BindingProvider bindingProvider = (BindingProvider) changeService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + SERVICE);
        }
        return changeService.iccidMaintenance(request);
    }

    @Override
    public es.gossan.telefonia.mm.reseller.it.movil.iccid_find.IccidMaintenanceRequestResponse findIccidChange(
            es.gossan.telefonia.mm.reseller.it.movil.iccid_find.IccidMaintenanceRequest request) {
        if (findService == null) {
            findService = new es.gossan.telefonia.mm.reseller.it.movil.iccid_find.CableIccid().getCableIccidSoapService();
            BindingProvider bindingProvider = (BindingProvider) findService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + SERVICE);
        }
        return findService.iccidMaintenance(request);
    }

}
