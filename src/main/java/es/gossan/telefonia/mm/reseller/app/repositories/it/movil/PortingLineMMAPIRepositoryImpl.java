package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("portingLineMMAPIRepository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class PortingLineMMAPIRepositoryImpl implements PortingLineMMAPIRepository {

    private static final String PORTING_SERVICE_NAME = "/cableMsisdnsPorting";

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.CableMsisdnsPortingPort operadoresMovil = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.CableMsisdnsPortingPort portabilidadMovil = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.CableMsisdnsPortingPort listadosPortabilidadesService = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.CableMsisdnsPortingPort detallePortabilidadService = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.CableMsisdnsPortingPort cancelarPortabilidad = null;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.MsisdnsPortingMaintenanceRequestResponse operadores(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.MsisdnsPortingMaintenanceRequest request) {
        if (operadoresMovil == null) {
            operadoresMovil = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.CableMsisdnsPorting()
                    .getCableMsisdnsPortingSoapService();
            BindingProvider bindingProvider = (BindingProvider) operadoresMovil;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + PORTING_SERVICE_NAME);
        }
        return operadoresMovil.msisdnsPortingMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.MsisdnsPortingMaintenanceRequestResponse portabilidad(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.MsisdnsPortingMaintenanceRequest request) {
        if (portabilidadMovil == null) {
            portabilidadMovil = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.CableMsisdnsPorting()
                    .getCableMsisdnsPortingSoapService();
            BindingProvider bindingProvider = (BindingProvider) portabilidadMovil;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + PORTING_SERVICE_NAME);
        }
        return portabilidadMovil.msisdnsPortingMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.MsisdnsPortingMaintenanceRequestResponse listadosPortabilidades(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.MsisdnsPortingMaintenanceRequest request) {
        if (listadosPortabilidadesService == null) {
            listadosPortabilidadesService = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.CableMsisdnsPorting()
                    .getCableMsisdnsPortingSoapService();
            BindingProvider bindingProvider = (BindingProvider) listadosPortabilidadesService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + PORTING_SERVICE_NAME);
        }
        return listadosPortabilidadesService.msisdnsPortingMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.MsisdnsPortingMaintenanceRequestResponse consultaDetallePortabilidad(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.MsisdnsPortingMaintenanceRequest request) {
        if (detallePortabilidadService == null) {
            detallePortabilidadService = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.CableMsisdnsPorting()
                    .getCableMsisdnsPortingSoapService();
            BindingProvider bindingProvider = (BindingProvider) detallePortabilidadService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + PORTING_SERVICE_NAME);
        }
        return detallePortabilidadService.msisdnsPortingMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.MsisdnsPortingMaintenanceRequestResponse cancelarPortabilidad(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.MsisdnsPortingMaintenanceRequest request) {
        if (cancelarPortabilidad == null) {
            cancelarPortabilidad = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.CableMsisdnsPorting()
                    .getCableMsisdnsPortingSoapService();
            BindingProvider bindingProvider = (BindingProvider) cancelarPortabilidad;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + PORTING_SERVICE_NAME);
        }
        return cancelarPortabilidad.msisdnsPortingMaintenance(request);
    }

}
