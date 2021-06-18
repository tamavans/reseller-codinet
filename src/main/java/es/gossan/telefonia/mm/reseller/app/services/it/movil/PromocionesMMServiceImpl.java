package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.HashMap;
import java.util.Map;

import javax.validation.constraints.NotEmpty;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.security.ConnectionData;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Promocion;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.PromocionesLineMMAPIRepository;
import es.gossan.telefonia.mm.reseller.app.services.MailService;

@Service("promocionesMMService")
@Profile("server")
public class PromocionesMMServiceImpl extends MasMovilBasicBusiness implements PromocionesMMService {

    private static final Logger LOGGER = LogManager.getLogger(PromocionesMMServiceImpl.class);

    private static final String SERVICE_NAME = "PROMOCIONES_ESP";

    private static final String GET_PROMO_START_WITH = "app.reseller.it.mm.movil.config.product_";
    private static final String GET_PROMO_ENDS_WITH = ".promo";

    @NotEmpty
    @Value("${app.reseller.promociones.error.email}")
    private String promocionesErrorMail;

    @NotEmpty
    @Value("${app.reseller.promociones.error.template}")
    private String promocionesErrorTemplate;

    @Autowired
    private Environment env;

    @Autowired
    private MailService mailService;

    @Autowired
    private PromocionesLineMMAPIRepository promocionesLineMMAPIRepository;

    @Override
    public void addPromo(Promocion promo) {

        setUpPromo(promo);

        if (!StringUtils.isBlank(promo.getId())) {
            try {
                ConnectionData connectionData = getConnectionData();

                es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.ObjectFactory();
                es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.MsisdnsMaintenanceRequest request = factory
                        .createMsisdnsMaintenanceRequest();

                request.setSoapRequest(factory.createSoapRequest());
                request.getSoapRequest().setOperation(factory.createOperation());
                request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
                request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
                request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
                request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
                request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
                request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
                request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.PROMOCIONES_ESP.name());
                request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

                request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(promo.getLine().getCustomer().getRefClienteMasMovil());

                request.getSoapRequest().getOperation().setActivate(factory.createActivate());

                request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
                request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(promo.getLine().getMsisdns());

                request.getSoapRequest().getOperation().getActivate().setLineServices(factory.createLineServices());
                request.getSoapRequest().getOperation().getActivate().getLineServices().setServiceAction(promo.getId());

                es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones.MsisdnsMaintenanceRequestResponse response = promocionesLineMMAPIRepository
                        .addPromocion(request);

                if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
                    if (!StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")
                            && !StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "PROMOCIONES_ESP-OK")) {
                        throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                                .append(" - ").append(response.getReturn().getActivationCode()).toString());
                    }
                } else {
                    throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
                }
            } catch (Exception ex) {
                LOGGER.error(ex.getMessage(), ex);
                sendErrorMail(promo, ex.getMessage());
            }
        }
    }

    private void setUpPromo(Promocion promo) {
        if (StringUtils.isBlank(promo.getId())) {
            promo.setId(getPromo(promo.getLine().getProduct()));
        }
    }

    private String getPromo(String product) {
        return env.getProperty(new StringBuilder(GET_PROMO_START_WITH).append(product).append(GET_PROMO_ENDS_WITH).toString());
    }

    private void sendErrorMail(Promocion promo, String message) {
        new Thread(() -> {
            Map<String, Object> map = new HashMap<String, Object>();
            map.put("line", promo.getLine());
            map.put("msgError", message);
            mailService.sendMessage(promocionesErrorTemplate, promocionesErrorMail,
                    new StringBuilder("Error alta promocion: ").append(StringUtils.substring(message, 0, 100)).toString(), map);
        }).start();
    }
}
