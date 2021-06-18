package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface IccidLineMMAPIRespository {

    es.gossan.telefonia.mm.reseller.it.movil.iccid_change.IccidMaintenanceRequestResponse changeIccid(
            es.gossan.telefonia.mm.reseller.it.movil.iccid_change.IccidMaintenanceRequest request);

    es.gossan.telefonia.mm.reseller.it.movil.iccid_find.IccidMaintenanceRequestResponse findIccidChange(
            es.gossan.telefonia.mm.reseller.it.movil.iccid_find.IccidMaintenanceRequest request);
}
