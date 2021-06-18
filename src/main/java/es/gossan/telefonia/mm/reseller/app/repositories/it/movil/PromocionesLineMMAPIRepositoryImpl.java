package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.MsisdnsMaintenanceRequest;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.MsisdnsMaintenanceRequestResponse;

@Component("promocionesLineMMAPIRepositoryImpl")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class PromocionesLineMMAPIRepositoryImpl implements PromocionesLineMMAPIRepository {

    private final String SERVICE = "/cableMsisdns";

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.CableMsisdnsPort addPromocionesService = null;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    @Override
    public MsisdnsMaintenanceRequestResponse addPromocion(MsisdnsMaintenanceRequest request) {
        if (addPromocionesService == null) {
            addPromocionesService = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) addPromocionesService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + SERVICE);
        }
        return addPromocionesService.msisdnsMaintenance(request);
    }

}
