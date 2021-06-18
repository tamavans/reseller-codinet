package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("callConsumptionLineMMAPIRepository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class CallConsumptionLineMMAPIRepositoryImpl implements CallConsumptionLineMMAPIRespository {

    private static final String SERVICE_NAME = "/cableMsisdns";

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.CableMsisdnsPort callService;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    @Override
    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse lineConsumption(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequest request) {
        if (callService == null) {
            callService = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) callService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + SERVICE_NAME);
        }
        return callService.msisdnsMaintenance(request);
    }

}
