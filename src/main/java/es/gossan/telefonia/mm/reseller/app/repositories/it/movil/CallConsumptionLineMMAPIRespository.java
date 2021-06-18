package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

public interface CallConsumptionLineMMAPIRespository {
    es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse lineConsumption(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequest request);
}
