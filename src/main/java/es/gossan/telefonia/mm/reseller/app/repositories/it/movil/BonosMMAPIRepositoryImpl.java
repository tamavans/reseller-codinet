package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("bonosMMAPIRepository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class BonosMMAPIRepositoryImpl implements BonosMMAPIRepository {

    private static final String LINE_SERVICE_NAME = "/cableMsisdns";

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.CableMsisdnsPort addService = null;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    @Override
    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.MsisdnsMaintenanceRequestResponse addBonus(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.MsisdnsMaintenanceRequest request) {
        if (addService == null) {
            addService = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) addService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + LINE_SERVICE_NAME);
        }
        return addService.msisdnsMaintenance(request);
    }
}
