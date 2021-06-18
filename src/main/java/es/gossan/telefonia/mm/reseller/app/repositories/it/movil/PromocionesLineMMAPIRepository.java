package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface PromocionesLineMMAPIRepository {

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.MsisdnsMaintenanceRequestResponse addPromocion(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.MsisdnsMaintenanceRequest request);
}
