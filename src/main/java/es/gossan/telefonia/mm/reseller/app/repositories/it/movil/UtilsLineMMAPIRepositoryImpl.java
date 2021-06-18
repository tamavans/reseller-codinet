package es.gossan.telefonia.mm.reseller.app.repositories.it.movil;

import javax.validation.constraints.NotEmpty;
import javax.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("utilsLineMMAPIRepository")
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class UtilsLineMMAPIRepositoryImpl implements UtilsLineMMAPIRepository {

    private static final String UTILS_SERVICE_NAME = "/cableMsisdnUtils";

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.CableMsisdnUtilsPort products = null;

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.service_url}")
    private String urlService;

    static {
        System.setProperty("com.sun.xml.ws.transport.http.client.HttpTransportPipe.dump", "true");
        System.setProperty("com.sun.xml.ws.transport.http.HttpAdapter.dump", "true");
        System.setProperty("com.sun.xml.internal.ws.transport.http.client.HttpTransportPipe.dump", "true");
        System.setProperty("com.sun.xml.internal.ws.transport.http.HttpAdapter.dump", "true");
        System.setProperty("com.sun.xml.ws.transport.http.HttpAdapter.dumpTreshold", "99999999");
        System.setProperty("com.sun.xml.internal.ws.transport.http.HttpAdapter.dumpTreshold", "99999999");
    }

    public es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.MsisdnUtilsMaintenanceRequestResponse product(
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.MsisdnUtilsMaintenanceRequest request) {
        if (products == null) {
            products = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.CableMsisdnUtils().getCableMsisdnUtilsSoapService();
            BindingProvider bindingProvider = (BindingProvider) products;
            bindingProvider.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, urlService + UTILS_SERVICE_NAME);
        }
        return products.msisdnUtilsMaintenance(request);
    }

}
