package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.security.ConnectionData;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.BonosMMAPIRepository;

@Service
public class BonosAdicionalesMMServiceImpl extends MasMovilBasicBusiness implements BonosAdicionalesMMService {

    private static final String BONO_ID = "app.reseller.it.mm.movil.config.bonos.adicionales.id_";
    private static final String BONO_NAME = "app.reseller.it.mm.movil.config.bonos.adicionales.name_";
    private static final String SERVICE_NAME = "MSISDNS_BONUS";

    @Autowired
    private Environment env;

    @Autowired
    private BonosMMAPIRepository bonosMMAPIRepository;

    @Override
    public List<Bono> findAll() {
        Map<String, String> bonosMap = new HashMap<>();
        String idBono = null;
        for (int i = 1; i < 1000; i++) {
            idBono = env.getProperty(BONO_ID + String.valueOf(i));
            if (StringUtils.isBlank(idBono))
                break;
            bonosMap.put(idBono, env.getProperty(BONO_NAME + idBono));
        }

        return bonosMap.entrySet().stream().map(e -> Bono.builder().id(e.getKey()).name(e.getValue()).build()).collect(Collectors.toList());

    }

    @Override
    public void addBonus(Line line, Bono bono) throws BusinessException {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnsMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.ALTA_BONO_ADICIONAL.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());
        request.getSoapRequest().getOperation().getActivate().setLineProductDetails(factory.createLineProductDetails());
        request.getSoapRequest().getOperation().getActivate().getLineProductDetails().setBonoAlta(bono.getId());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = bonosMMAPIRepository.addBonus(request);
        } catch (Exception ex) {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
        }
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (!StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }
    }
}
