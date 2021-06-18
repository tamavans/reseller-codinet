package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("lineMMAPIRepository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class LineMMAPIRepositoryImpl implements LineMMAPIRepository {

    private static final String LINE_SERVICE_NAME = "/cableMsisdns";

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.CableMsisdnsPort createLine = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.CableMsisdnsPort findLine = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.CableMsisdnsPort updateLineStatus = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.CableMsisdnsPort updateProduct = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.CableMsisdnsPort deleteProduct = null;
    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.CableMsisdnsPort roamingServices = null;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    // static {
    // System.setProperty("com.sun.xml.ws.transport.http.client.HttpTransportPipe.dump", "true");
    // System.setProperty("com.sun.xml.ws.transport.http.HttpAdapter.dump", "true");
    // System.setProperty("com.sun.xml.internal.ws.transport.http.client.HttpTransportPipe.dump", "true");
    // System.setProperty("com.sun.xml.internal.ws.transport.http.HttpAdapter.dump", "true");
    // System.setProperty("com.sun.xml.ws.transport.http.HttpAdapter.dumpTreshold", "99999999");
    // System.setProperty("com.sun.xml.internal.ws.transport.http.HttpAdapter.dumpTreshold", "99999999");
    //
    // }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.MsisdnsMaintenanceRequestResponse createLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.MsisdnsMaintenanceRequest request) {
        if (createLine == null) {
            createLine = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) createLine;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + LINE_SERVICE_NAME);
        }
        return createLine.msisdnsMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.MsisdnsMaintenanceRequestResponse deleteLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.MsisdnsMaintenanceRequest request) {
        if (deleteProduct == null) {
            deleteProduct = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) deleteProduct;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + LINE_SERVICE_NAME);
        }
        return deleteProduct.msisdnsMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.MsisdnsMaintenanceRequestResponse modifyLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.MsisdnsMaintenanceRequest request) {
        if (updateProduct == null) {
            updateProduct = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) updateProduct;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + LINE_SERVICE_NAME);
        }
        return updateProduct.msisdnsMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequestResponse findLine(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequest request) {
        if (findLine == null) {
            findLine = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) findLine;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + LINE_SERVICE_NAME);
        }
        return findLine.msisdnsMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.MsisdnsMaintenanceRequestResponse updateLineServices(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.MsisdnsMaintenanceRequest request) {
        if (updateLineStatus == null) {
            updateLineStatus = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) updateLineStatus;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + LINE_SERVICE_NAME);
        }
        return updateLineStatus.msisdnsMaintenance(request);
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.MsisdnsMaintenanceRequestResponse roamingServices(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.MsisdnsMaintenanceRequest request) {
        if (roamingServices == null) {
            roamingServices = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.CableMsisdns().getCableMsisdnsSoapService();
            BindingProvider bindingProvider = (BindingProvider) roamingServices;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + LINE_SERVICE_NAME);
        }
        return roamingServices.msisdnsMaintenance(request);
    }
}
