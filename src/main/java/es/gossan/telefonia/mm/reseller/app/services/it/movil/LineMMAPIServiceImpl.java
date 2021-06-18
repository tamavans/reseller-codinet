package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.component.GenerateBonusId;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.documents.security.ConnectionData;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ApunteConsumo;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ConsultaConsumo;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidReason;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidStatus;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Risk;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.RiskAction;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.CallConsumptionLineMMAPIRespository;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.IccidLineMMAPIRespository;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.LineMMAPIRepository;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.RiskLineMMAPIRepository;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.AtributosBonos;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.MsisdnsRiskMaintenanceRequestResponse;

@Service("lineMMAPIServiceImpl")
@Profile("server")
public class LineMMAPIServiceImpl extends MasMovilBasicBusiness implements LineMMAPIService {

    private static final Logger LOGGER = LogManager.getLogger(LineMMAPIServiceImpl.class);
    private static final String SERVICE_NAME = "MSISDNS";
    @Autowired
    private GenerateBonusId generateBonusId;
    @Autowired
    private LineMMAPIRepository lineMMAPIRepository;
    @Autowired
    private RiskLineMMAPIRepository risklineMMAPIRepository;
    @Autowired
    private IccidLineMMAPIRespository iccidLineMMAPIRespository;
    @Autowired
    private CallConsumptionLineMMAPIRespository callConsumptionLineMMAPIRespository;
    @Autowired
    private MessagesUtils messagesUtils;

    private SimpleDateFormat dateFormat = null;

    public LineMMAPIServiceImpl() {
        dateFormat = new SimpleDateFormat(Constantes.DateFormat.MM_DATE);
    }

    public void createLineDTO(Line line) throws BusinessException, RuleException {
        String bonoIdUnico = null;

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.ObjectFactory();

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
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.NEWLINE.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setIccid(line.getIccid());

        request.getSoapRequest().getOperation().getActivate().setLineProductDetails(factory.createLineProductDetails());
        request.getSoapRequest().getOperation().getActivate().getLineProductDetails().setProductProfile(line.getProduct());

        if (line.getShareBonus() != null) {
            AtributosBonos atributo = factory.createAtributosBonos();
            atributo.setIdBono(line.getShareBonus().getId());
            atributo.setNombreParametro("IdUnicoBono");
            if (StringUtils.isBlank(line.getShareBonus().getIdBonusShare())) {
                bonoIdUnico = generateBonusId.getBonusId(line.getCustomer());
                line.getShareBonus().setIdBonusShare(bonoIdUnico);
            }
            atributo.setValorParametro(StringUtils.trim(line.getShareBonus().getIdBonusShare()));
            request.getSoapRequest().getOperation().getActivate().getAtributosBonos().add(atributo);

            atributo = factory.createAtributosBonos();
            atributo.setIdBono(line.getShareBonus().getId());
            atributo.setNombreParametro("MaxPorcentaje");
            atributo.setValorParametro(StringUtils.trim(line.getShareBonus().getProfile()));
            request.getSoapRequest().getOperation().getActivate().getAtributosBonos().add(atributo);
        }

        if (line.getBonos() != null && !line.getBonos().isEmpty()) {
            StringBuilder sbuild = new StringBuilder();
            for (Bono bono : line.getBonos()) {
                sbuild.append(bono.getId()).append(";");
            }
            request.getSoapRequest().getOperation().getActivate().getLineProductDetails().setBonosAlta(sbuild.substring(0, sbuild.length() - 1));
        }
        if (line.getShareBonus() != null) {
            String txtBonos = request.getSoapRequest().getOperation().getActivate().getLineProductDetails().getBonosAlta();
            request.getSoapRequest().getOperation().getActivate().getLineProductDetails()
                    .setBonosAlta(StringUtils.isBlank(txtBonos) ? line.getShareBonus().getId() : txtBonos + ";" + line.getShareBonus().getId());
        }

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = lineMMAPIRepository.createLine(request);
        } catch (Exception ex) {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
        }
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (!StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            } else {
                if (line.getShareBonus() != null && !StringUtils.isBlank(bonoIdUnico)) {
                    line.getShareBonus().setIdBonusShare(bonoIdUnico);
                }
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }
    }

    public void bajaLineDTO(Line line) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.ObjectFactory();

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
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.ERASED.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_erased.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = lineMMAPIRepository.deleteLine(request);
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

    public void updateLineDTO(Line line, Date changeDate) throws BusinessException, RuleException {
        String bonoIdUnico = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.ObjectFactory();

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
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.CHANGE_PRODUCT.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());
        request.getSoapRequest().getOperation().getInstruction().setFechaCambioProducto(changeDate != null ? dateFormat.format(changeDate) : null);

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());
        request.getSoapRequest().getOperation().getActivate().setLineProductDetails(factory.createLineProductDetails());
        request.getSoapRequest().getOperation().getActivate().getLineProductDetails().setProductProfile(line.getProduct());

        if (line.getShareBonus() != null) {
            es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.AtributosBonos atributo = factory.createAtributosBonos();
            atributo.setIdBono(line.getShareBonus().getId());
            atributo.setNombreParametro("IdUnicoBono");

            if (StringUtils.isBlank(line.getShareBonus().getIdBonusShare())) {
                bonoIdUnico = generateBonusId.getBonusId(line.getCustomer());
                line.getShareBonus().setIdBonusShare(bonoIdUnico);
                atributo.setValorParametro(bonoIdUnico);
            } else {
                atributo.setValorParametro(StringUtils.trim(line.getShareBonus().getIdBonusShare()));
            }
            request.getSoapRequest().getOperation().getActivate().getAtributosBonos().add(atributo);

            atributo = factory.createAtributosBonos();
            atributo.setIdBono(line.getShareBonus().getId());
            atributo.setNombreParametro("MaxPorcentaje");
            atributo.setValorParametro(StringUtils.trim(line.getShareBonus().getProfile()));
            request.getSoapRequest().getOperation().getActivate().getAtributosBonos().add(atributo);
        }

        if (line.getBonos() != null && !line.getBonos().isEmpty()) {
            StringBuilder sbuild = new StringBuilder();
            for (Bono bono : line.getBonos()) {
                sbuild.append(bono.getId()).append(";");
            }
            request.getSoapRequest().getOperation().getActivate().getLineProductDetails().setBonosAlta(sbuild.substring(0, sbuild.length() - 1));
        }
        if (line.getShareBonus() != null) {
            String txtBonos = request.getSoapRequest().getOperation().getActivate().getLineProductDetails().getBonosAlta();
            request.getSoapRequest().getOperation().getActivate().getLineProductDetails()
                    .setBonosAlta(StringUtils.isBlank(txtBonos) ? line.getShareBonus().getId() : txtBonos + ";" + line.getShareBonus().getId());
        }

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = lineMMAPIRepository.modifyLine(request);
        } catch (Exception ex) {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
        }
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (!StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            } else {
                if (line.getShareBonus() != null && !StringUtils.isBlank(bonoIdUnico)) {
                    line.getShareBonus().setIdBonusShare(bonoIdUnico);
                }
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }
    }

    public List<MasMovilLine> findLineDTO(Line line) throws BusinessException, RuleException {
        List<MasMovilLine> list = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.ObjectFactory();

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
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.FIND.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setFind(factory.createFind());
        if (!StringUtils.isBlank(line.getMsisdns()))
            request.getSoapRequest().getOperation().getFind().setMsisdn(line.getMsisdns());
        if (!StringUtils.isBlank(line.getIccid()))
            request.getSoapRequest().getOperation().getFind().setIccid(line.getIccid());
        // if (!StringUtils.isBlank(line.getFechaAlta()))
        // request.getSoapRequest().getOperation().getFind().setActivateDate(line.getFechaAlta());
        // if (!StringUtils.isBlank(line.getEstado()))
        // request.getSoapRequest().getOperation().getFind().setStatus(line.getEstado());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = lineMMAPIRepository.findLine(request);
        } catch (Exception ex) {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
        }
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                list = new ArrayList<>();
                MasMovilLine dto = null;
                if (response.getReturn().getMsisdnList() != null && response.getReturn().getMsisdnList().getMsisdn() != null
                        && !response.getReturn().getMsisdnList().getMsisdn().isEmpty()) {
                    es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequestResponse.Return.MsisdnList.Msisdn item = null;
                    for (int i = 0, max = response.getReturn().getMsisdnList().getMsisdn().size(); i < max; i++) {
                        item = response.getReturn().getMsisdnList().getMsisdn().get(i);

                        dto = new MasMovilLine();
                        dto.setMsisdns(item.getMsisdn());
                        dto.setCustomer(Customer.builder().refClienteMasMovil(item.getRefCustomerId()).build());

                        dto.setActivateDate(item.getActivateDate());
                        dto.setStatus(item.getStatus());
                        if (!StringUtils.isBlank(item.getStatus())) {
                            try {
                                dto.setStatusDescription(messagesUtils.getMessage(FinalkeyProperties.LINE_MASMOVIL_STATUS + item.getStatus()));
                            } catch (Exception ex) {
                                LOGGER.error(ex.getMessage(), ex);
                            }
                        }
                        dto.setStatusDate(item.getStatusDate());

                        dto.setProduct(item.getProductProfile());

                        dto.setIccid(item.getIccid());
                        dto.setPuk(item.getPuk());
                        dto.setTypeIccid(item.getTypeIccid());

                        if (response.getReturn().getMsisdnList().getDataBonus() != null
                                && i < response.getReturn().getMsisdnList().getDataBonus().size()) {
                            es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus dataBonus = response
                                    .getReturn().getMsisdnList().getDataBonus().get(i);
                            if (dataBonus != null && dataBonus.getMsisdnBonus() != null && !dataBonus.getMsisdnBonus().isEmpty()) {
                                dto.setBonos(new ArrayList<>());
                                for (es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus.MsisdnBonus bitem : dataBonus
                                        .getMsisdnBonus()) {
                                    if (StringUtils.isBlank(bitem.getIdUnicoBonoCompartido())) {
                                        dto.getBonos()
                                                .add(Bono.builder().id(bitem.getIdBonus()).name(bitem.getBonusDescription())
                                                        .price(bitem.getBonusPrice()).idBonusShare(bitem.getIdUnicoBonoCompartido())
                                                        .profile(bitem.getPorcentaje()).build());
                                    } else {
                                        dto.setShareBonus(
                                                Bono.builder().id(bitem.getIdBonus()).name(bitem.getBonusDescription()).price(bitem.getBonusPrice())
                                                        .idBonusShare(bitem.getIdUnicoBonoCompartido()).profile(bitem.getPorcentaje()).build());
                                    }
                                }
                            }

                            if (response.getReturn().getMsisdnList().getDataBonusAditionals() != null
                                    && !response.getReturn().getMsisdnList().getDataBonusAditionals().isEmpty()) {
                                dto.setAddtionalBonos(new ArrayList<>());
                                for (es.gossan.telefonia.mm.reseller.it.movil.msisdns_find.MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals addtionalBonus : response
                                        .getReturn().getMsisdnList().getDataBonusAditionals()) {
                                    if (addtionalBonus.getMsisdnBonusAditional() != null) {
                                        dto.getAddtionalBonos()
                                                .add(Bono.builder().id(addtionalBonus.getMsisdnBonusAditional().getIdBonusAditional())
                                                        .name(addtionalBonus.getMsisdnBonusAditional().getBonusAditionalDescription())
                                                        .price(addtionalBonus.getMsisdnBonusAditional().getBonusAditionalPrice())
                                                        .status(addtionalBonus.getMsisdnBonusAditional().getBonusAditionalStatus()).build());
                                    }
                                }
                            }

                        }

                        list.add(dto);
                    }
                }
            } else {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }
        return list;
    }

    public void updateLineState(Line line, StatusLineAction action) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.ObjectFactory();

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
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.SERVICE.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());

        request.getSoapRequest().getOperation().getActivate().setLineServices(factory.createLineServices());
        request.getSoapRequest().getOperation().getActivate().getLineServices().setServiceAction(action.getCode());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_services.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = lineMMAPIRepository.updateLineServices(request);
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

    public void roamingServices(Line line, Boolean action) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.ObjectFactory();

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
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.CHANGE_ROAMING.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());

        request.getSoapRequest().getOperation().getActivate().setRoaming(factory.createRoaming());
        request.getSoapRequest().getOperation().getActivate().getRoaming().setActivar(Boolean.TRUE.equals(action) ? "A" : "D");

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_roaming.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = lineMMAPIRepository.roamingServices(request);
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

    public List<Risk> queryRisk(Line line) throws BusinessException, RuleException {
        List<Risk> list = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.MsisdnsRiskMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnsRiskMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.GETRISK.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());
        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk.MsisdnsRiskMaintenanceRequestResponse response = null;
        try {
            response = risklineMMAPIRepository.getRisk(request);
        } catch (Exception ex) {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
        }
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {

                if (response.getReturn().getRiskDetails() != null && response.getReturn().getRiskDetails().getRisk() != null) {
                    list = new ArrayList<Risk>();
                    for (MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails.Risk item : response.getReturn().getRiskDetails().getRisk()) {
                        list.add(Risk.builder().margin(item.getRiesgoMargen()).increase(item.getAmpliacion()).amount(item.getPrecio())
                                .autolock("S".equalsIgnoreCase(item.getTipoAutoBloqueo()) || "1".equalsIgnoreCase(item.getTipoAutoBloqueo()))
                                .autoUnlock("S".equalsIgnoreCase(item.getTipoAutoDesbloqueo()) || "1".equalsIgnoreCase(item.getTipoAutoDesbloqueo()))
                                .build());
                    }
                }
            } else {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }
        return list;
    }

    public void changeRisk(Line line, RiskAction action, String amount) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.MsisdnsRiskMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnsRiskMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.MODRISK.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());

        request.getSoapRequest().getOperation().getActivate().setRiskServices(factory.createRiskServices());

        request.getSoapRequest().getOperation().getActivate().getRiskServices().setRiskAction(action.getAction());
        request.getSoapRequest().getOperation().getActivate().getRiskServices().setRiskAmount(amount);

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk.MsisdnsRiskMaintenanceRequestResponse response = null;
        try {
            response = risklineMMAPIRepository.updateRisk(request);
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

    public void changeSim(Line line, IccidReason reason) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.iccid_change.IccidMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.iccid_change.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.iccid_change.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createIccidMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.CHANGE_ICCID.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().setChangeIccid(factory.createChangeIccid());
        request.getSoapRequest().getOperation().getChangeIccid().setMsisdn(line.getMsisdns());
        request.getSoapRequest().getOperation().getChangeIccid().setIccidReplacement(line.getIccid());
        request.getSoapRequest().getOperation().getChangeIccid().setChangeReason(reason.name());

        es.gossan.telefonia.mm.reseller.it.movil.iccid_change.IccidMaintenanceRequestResponse response = null;
        try {
            response = iccidLineMMAPIRespository.changeIccid(request);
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

    public IccidStatus statusChangeSim(Line line) throws BusinessException, RuleException {
        IccidStatus.IccidStatusBuilder iccidBuilder = IccidStatus.builder();
        es.gossan.telefonia.mm.reseller.it.movil.iccid_find.IccidMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.iccid_find.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.iccid_find.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createIccidMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.FIND_CHANGE.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().setFind(factory.createFind());
        request.getSoapRequest().getOperation().getFind().setMsisdn(line.getMsisdns());
        if (!StringUtils.isBlank(line.getIccid())) {
            request.getSoapRequest().getOperation().getFind().setIccidReplacement(line.getIccid());

        }

        es.gossan.telefonia.mm.reseller.it.movil.iccid_find.IccidMaintenanceRequestResponse response = null;
        try {
            response = iccidLineMMAPIRespository.findIccidChange(request);
        } catch (Exception ex) {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
        }
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {

                if (response.getReturn().getChangesList() != null && response.getReturn().getChangesList().getIccdChange() != null) {
                    iccidBuilder.changeReason(response.getReturn().getChangesList().getIccdChange().getChangeReason())

                            .date(response.getReturn().getChangesList().getIccdChange().getDate())

                            .description(response.getReturn().getChangesList().getIccdChange().getDescription())

                            .hour(response.getReturn().getChangesList().getIccdChange().getHour())

                            .iccid(response.getReturn().getChangesList().getIccdChange().getIccid())

                            .iccidReplacement(response.getReturn().getChangesList().getIccdChange().getIccidReplacement())

                            .msisdn(response.getReturn().getChangesList().getIccdChange().getMsisdn())

                            .status(response.getReturn().getChangesList().getIccdChange().getStatus());
                }
            } else {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }

        return iccidBuilder.build();
    }

    public ConsultaConsumo consumption(Line line) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.ObjectFactory();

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
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.CONSUMPTION.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
        request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());
        if (line.getCreateDate() != null) {
            LocalDate localDate = line.getCreateDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            request.getSoapRequest().getOperation().getActivate().getLineDetails()
                    .setMonth(new DecimalFormat("00").format(localDate.getMonthValue()));
            request.getSoapRequest().getOperation().getActivate().getLineDetails().setYear(String.valueOf(localDate.getYear()));
        }

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse response = null;
        try {
            response = callConsumptionLineMMAPIRespository.lineConsumption(request);
        } catch (Exception ex) {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
        }
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                if (response.getReturn().getConsumption() != null) {
                    ConsultaConsumo.ConsultaConsumoBuilder consumo = ConsultaConsumo.builder();

                    if (response.getReturn().getConsumption().getVoiceMobile() != null
                            && response.getReturn().getConsumption().getVoiceMobile().getMsisdn() != null
                            && !response.getReturn().getConsumption().getVoiceMobile().getMsisdn().isEmpty()) {
                        consumo.voiceMobile(msisdnsListToApunte(response.getReturn().getConsumption().getVoiceMobile().getMsisdn()));
                    }

                    if (response.getReturn().getConsumption().getVoiceNational() != null
                            && response.getReturn().getConsumption().getVoiceNational().getMsisdn() != null
                            && !response.getReturn().getConsumption().getVoiceNational().getMsisdn().isEmpty()) {
                        consumo.voiceNational(msisdnsListToApunte(response.getReturn().getConsumption().getVoiceNational().getMsisdn()));
                    }

                    if (response.getReturn().getConsumption().getVoiceInternational() != null
                            && response.getReturn().getConsumption().getVoiceInternational().getMsisdn() != null
                            && !response.getReturn().getConsumption().getVoiceInternational().getMsisdn().isEmpty()) {
                        consumo.voiceInternational(msisdnsListToApunte(response.getReturn().getConsumption().getVoiceInternational().getMsisdn()));
                    }

                    if (response.getReturn().getConsumption().getIntelligentNetwork() != null
                            && response.getReturn().getConsumption().getIntelligentNetwork().getMsisdn() != null
                            && !response.getReturn().getConsumption().getIntelligentNetwork().getMsisdn().isEmpty()) {
                        consumo.intelligentNetwork(msisdnsListToApunte(response.getReturn().getConsumption().getIntelligentNetwork().getMsisdn()));
                    }

                    if (response.getReturn().getConsumption().getData() != null && response.getReturn().getConsumption().getData().getMsisdn() != null
                            && !response.getReturn().getConsumption().getData().getMsisdn().isEmpty()) {
                        consumo.data(msisdnsListToApunte(response.getReturn().getConsumption().getData().getMsisdn()));
                    }

                    return consumo.build();
                }
            } else {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            }

        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }

        /*
         * ConsultaConsumo.ConsultaConsumoBuilder consumo = ConsultaConsumo.builder();
         * 
         * consumo.voiceMobile(Arrays.asList(ApunteConsumo.builder().calledNumber("609436428").callingNumber("636933162")
         * 
         * .destinationDetails("España-Móvil (CABLEMOVIL)")
         * 
         * .date("20200401").hour("110649").chartTimeSec("1061").price(0.00d).tariffPrice(1.61135067d).build()));
         * consumo.voiceInternational(Arrays.asList(ApunteConsumo.builder().calledNumber("609436428").callingNumber("636933162")
         * 
         * .destinationDetails("España-Móvil (CABLEMOVIL)")
         * 
         * .date("20200401").hour("110649").chartTimeSec("1061").price(0.00d).tariffPrice(1.61135067d).build()));
         * 
         * consumo.voiceNational(Arrays.asList(ApunteConsumo.builder().calledNumber("609436428").callingNumber("636933162")
         * 
         * .destinationDetails("España-Móvil (CABLEMOVIL)")
         * 
         * .date("20200401").hour("110649").chartTimeSec("1061").price(0.00d).tariffPrice(1.61135067d).build()));
         * consumo.data(Arrays.asList(ApunteConsumo.builder().calledNumber("609436428").callingNumber("636933162")
         * 
         * .destinationDetails("España-Móvil (CABLEMOVIL)")
         * 
         * .date("20200401").hour("110649").chartTimeSec("1061").price(0.00d).tariffPrice(1.61135067d).dataDownLink(123423d).dataUpLink(23434d)
         * .build())); return consumo.build();
         */
        return null;
    }

    private List<ApunteConsumo> msisdnsListToApunte(
            List<es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.Msisdn> msisdnsList) {
        List<ApunteConsumo> lista = new ArrayList<>(msisdnsList.size());
        ApunteConsumo apunte = null;
        for (es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.Msisdn msisdns : msisdnsList) {
            apunte = new ApunteConsumo();
            BeanUtils.copyProperties(msisdns, apunte);
            lista.add(apunte);
        }
        return lista;
    }
}
