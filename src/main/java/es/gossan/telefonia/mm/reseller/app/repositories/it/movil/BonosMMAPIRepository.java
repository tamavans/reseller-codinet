package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface BonosMMAPIRepository {
    es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.MsisdnsMaintenanceRequestResponse addBonus(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.MsisdnsMaintenanceRequest request);
}
