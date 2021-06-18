package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("riskLineMMAPIRepository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class RiskLineMMAPIRespositoryImpl implements RiskLineMMAPIRepository {

    private final String SERVICE = "/cableMsisdnsRisk";

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.CableMsisdnsRiskPort updateService = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.CableMsisdnsRiskPort getService = null;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    @Override
    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.MsisdnsRiskMaintenanceRequestResponse getRisk(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.MsisdnsRiskMaintenanceRequest request) {
        if (getService == null) {
            getService = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.CableMsisdnsRisk().getCableMsisdnsRiskSoapService();
            BindingProvider bindingProvider = (BindingProvider) getService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + SERVICE);
        }
        return getService.msisdnsRiskMaintenance(request);
    }

    @Override
    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.MsisdnsRiskMaintenanceRequestResponse updateRisk(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.MsisdnsRiskMaintenanceRequest request) {
        if (updateService == null) {
            updateService = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.CableMsisdnsRisk().getCableMsisdnsRiskSoapService();
            BindingProvider bindingProvider = (BindingProvider) updateService;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + SERVICE);
        }
        return updateService.msisdnsRiskMaintenance(request);
    }

}
