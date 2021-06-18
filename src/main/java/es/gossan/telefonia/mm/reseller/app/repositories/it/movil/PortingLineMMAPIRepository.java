package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface PortingLineMMAPIRepository {

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.MsisdnsPortingMaintenanceRequestResponse operadores(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.MsisdnsPortingMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.MsisdnsPortingMaintenanceRequestResponse portabilidad(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.MsisdnsPortingMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.MsisdnsPortingMaintenanceRequestResponse listadosPortabilidades(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.MsisdnsPortingMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.MsisdnsPortingMaintenanceRequestResponse consultaDetallePortabilidad(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.MsisdnsPortingMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.MsisdnsPortingMaintenanceRequestResponse cancelarPortabilidad(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.MsisdnsPortingMaintenanceRequest request);
}
