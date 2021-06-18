package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface LineMMAPIRepository {

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.MsisdnsMaintenanceRequestResponse createLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.MsisdnsMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.MsisdnsMaintenanceRequestResponse deleteLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.MsisdnsMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.MsisdnsMaintenanceRequestResponse modifyLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.MsisdnsMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequestResponse findLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.MsisdnsMaintenanceRequestResponse updateLineServices(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.MsisdnsMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.MsisdnsMaintenanceRequestResponse roamingServices(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.MsisdnsMaintenanceRequest request);

}
