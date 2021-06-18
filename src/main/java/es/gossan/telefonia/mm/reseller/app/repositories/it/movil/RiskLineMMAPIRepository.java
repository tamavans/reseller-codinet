package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface RiskLineMMAPIRepository {

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.MsisdnsRiskMaintenanceRequestResponse getRisk(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.MsisdnsRiskMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.MsisdnsRiskMaintenanceRequestResponse updateRisk(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.MsisdnsRiskMaintenanceRequest request);
}
