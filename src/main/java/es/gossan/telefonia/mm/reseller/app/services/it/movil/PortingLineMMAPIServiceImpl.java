package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.component.GenerateBonusId;
import es.gossan.telefonia.mm.reseller.app.documents.Address;
import es.gossan.telefonia.mm.reseller.app.documents.ContactInformation;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.PortLine;
import es.gossan.telefonia.mm.reseller.app.documents.SimCardType;
import es.gossan.telefonia.mm.reseller.app.documents.StatusMasMovil;
import es.gossan.telefonia.mm.reseller.app.documents.TipoDocumentoFiscal;
import es.gossan.telefonia.mm.reseller.app.documents.TypeCustomerPort;
import es.gossan.telefonia.mm.reseller.app.documents.security.ConnectionData;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Operator;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.PortingLineMMAPIRepository;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.MsisdnsPortingMaintenanceRequestResponse;

@Service("portingLineMMAPIService")
@Profile("server")
public class PortingLineMMAPIServiceImpl extends MasMovilBasicBusiness implements PortingLineMMAPIService {

    private static final String SERVICE_NAME = "PORTSERVICE";
    private static final Logger LOGGER = LogManager.getLogger(PortingLineMMAPIServiceImpl.class);
    @Autowired
    private PortingLineMMAPIRepository portingLineMMAPIRepository;
    @Autowired
    private GenerateBonusId generateBonusId;

    @Autowired
    private BonosMMService bonosMMService;
    private SimpleDateFormat formatDate = new SimpleDateFormat(Constantes.DateFormat.MM_DATE);

    public List<Operator> getOperators(Customer customer) throws BusinessException, RuleException {
        List<Operator> operadores = null;

        ConnectionData connectionData = getConnectionData();
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.MsisdnsPortingMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.ObjectFactory();
        request = factory.createMsisdnsPortingMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.GET_OPE.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());
        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(customer.getRefClienteMasMovil());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope.MsisdnsPortingMaintenanceRequestResponse response = portingLineMMAPIRepository
                .operadores(request);

        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {

                if (response.getReturn().getOperadores() != null && response.getReturn().getOperadores().getOperador() != null
                        && !response.getReturn().getOperadores().getOperador().isEmpty()) {
                    operadores = new ArrayList<Operator>();
                    for (MsisdnsPortingMaintenanceRequestResponse.Return.Operadores.Operador op : response.getReturn().getOperadores()
                            .getOperador()) {
                        operadores.add(Operator.builder().id(op.getIdOperador()).description(op.getDescripcion()).build());
                    }
                }
            } else {
                throw new RuleException(new StringBuilder().append(response.getReturn().getActivateDescription()).append(" - ")
                        .append(response.getReturn().getActivationCode()).toString());
            }
        } else {
            throw new BusinessException(new StringBuilder().append("Error").toString());
        }
        return operadores;
    }

    public String createPortLine(PortLine line) throws BusinessException, RuleException {
        String bonoIdUnico = null;
        String contratatoId = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.MsisdnsPortingMaintenanceRequest request = null;

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnsPortingMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.NEWPOR.name());

        contratatoId = getTransactionId();

        request.getSoapRequest().getOperation().getInstruction().setTransactionId(contratatoId);

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setNumberPortDetails(factory.createNumberPortDetails());
        request.getSoapRequest().getOperation().getActivate().setProductDetails(factory.createProductDetails());
        request.getSoapRequest().getOperation().getActivate().setClientDetails(factory.createClientDetails());
        request.getSoapRequest().getOperation().getActivate().setAddress(factory.createAddress());

        // NumberPortDetails
        request.getSoapRequest().getOperation().getActivate().getNumberPortDetails().setNewIccid(line.getIccid());
        if (line.getSimCardType() != null && SimCardType.PRE_PAY.equals(line.getSimCardType())) {
            request.getSoapRequest().getOperation().getActivate().getNumberPortDetails().setFromSIMCardNumber(line.getFromIccid());
        }
        request.getSoapRequest().getOperation().getActivate().getNumberPortDetails().setFromServiceProvider(line.getFromServiceProvider());
        request.getSoapRequest().getOperation().getActivate().getNumberPortDetails().setFromPhoneNumber(line.getMsisdns());
        request.getSoapRequest().getOperation().getActivate().getNumberPortDetails().setFromContractType(line.getSimCardType().getMasMovilId());
        request.getSoapRequest().getOperation().getActivate().getNumberPortDetails().setPortingDate(formatDate.format(line.getRequestDate())); // yyyymmdd

        // Product
        request.getSoapRequest().getOperation().getActivate().getProductDetails().setProductProfile(line.getProduct());
        if (line.getBonos() != null && !line.getBonos().isEmpty()) {
            StringBuilder sbuild = new StringBuilder();
            for (Bono bono : line.getBonos()) {
                sbuild.append(bono.getId()).append(";");
            }
            request.getSoapRequest().getOperation().getActivate().getProductDetails().setBonosAlta(sbuild.substring(0, sbuild.length() - 1));
        }

        // Share bonus
        if (line.getShareBonus() != null) {
            if (StringUtils.isBlank(request.getSoapRequest().getOperation().getActivate().getProductDetails().getBonosAlta())) {
                request.getSoapRequest().getOperation().getActivate().getProductDetails().setBonosAlta(line.getShareBonus().getId());
            } else {
                request.getSoapRequest().getOperation().getActivate().getProductDetails()
                        .setBonosAlta(request.getSoapRequest().getOperation().getActivate().getProductDetails().getBonosAlta() + ";"
                                + line.getShareBonus().getId());
            }
            request.getSoapRequest().getOperation().getActivate().setBonoCompartido(factory.createBonoCompartido());
            request.getSoapRequest().getOperation().getActivate().getBonoCompartido().setIdBonoCompartido(line.getShareBonus().getId());
            if (StringUtils.isBlank(line.getShareBonus().getIdBonusShare())) {
                bonoIdUnico = generateBonusId.getBonusId(line.getCustomer());
                request.getSoapRequest().getOperation().getActivate().getBonoCompartido().setIdUnicoBonoCompartido(bonoIdUnico);
            } else {
                request.getSoapRequest().getOperation().getActivate().getBonoCompartido()
                        .setIdUnicoBonoCompartido(line.getShareBonus().getIdBonusShare());
            }
            request.getSoapRequest().getOperation().getActivate().getBonoCompartido().setLineaFija("");
            request.getSoapRequest().getOperation().getActivate().getBonoCompartido().setPerfil(line.getShareBonus().getProfile());
        }

        // Titular
        request.getSoapRequest().getOperation().getActivate().getClientDetails().setIdentityValue(line.getTitular().getFiscalId());
        request.getSoapRequest().getOperation().getActivate().getClientDetails().setIdentityType(line.getTitular().getTipoDocumentoFiscal().name());

        if (TipoDocumentoFiscal.CIF.name().equals(request.getSoapRequest().getOperation().getActivate().getClientDetails().getIdentityType())) {
            request.getSoapRequest().getOperation().getActivate().getClientDetails().setCompanyName(line.getTitular().getName());
            // request.getSoapRequest().getOperation().getActivate().getClientDetails().setFirstName(line.getTitular().getName());
            request.getSoapRequest().getOperation().getActivate().getClientDetails().setClientType(TypeCustomerPort.COMPANY.getMasMovilId()); // empresa
        } else {
            request.getSoapRequest().getOperation().getActivate().getClientDetails().setFirstName(line.getTitular().getName());
            request.getSoapRequest().getOperation().getActivate().getClientDetails().setLastName(line.getTitular().getSurname());
            request.getSoapRequest().getOperation().getActivate().getClientDetails().setSecondLastName(line.getTitular().getSecondSurname());
            request.getSoapRequest().getOperation().getActivate().getClientDetails().setClientType(TypeCustomerPort.PERSON.getMasMovilId()); // particular
        }

        request.getSoapRequest().getOperation().getActivate().getClientDetails().setIdentityCountry(line.getTitular().getNationality());
        if (line.getTitular().getContactInformation() != null && !StringUtils.isBlank(line.getTitular().getContactInformation().getEmail()))
            request.getSoapRequest().getOperation().getActivate().getClientDetails()
                    .setContactMail(line.getTitular().getContactInformation().getEmail());
        if (line.getTitular().getContactInformation() != null && !StringUtils.isBlank(line.getTitular().getContactInformation().getPhone()))
            request.getSoapRequest().getOperation().getActivate().getClientDetails()
                    .setContactPhone(line.getTitular().getContactInformation().getPhone());

        request.getSoapRequest().getOperation().getActivate().getAddress().setCountry(line.getTitular().getAddress().getCountry());
        request.getSoapRequest().getOperation().getActivate().getAddress().setPostalTown(line.getTitular().getAddress().getProvince());
        request.getSoapRequest().getOperation().getActivate().getAddress().setLocality(line.getTitular().getAddress().getLocality());
        request.getSoapRequest().getOperation().getActivate().getAddress().setPostcode(line.getTitular().getAddress().getPostalCode());
        request.getSoapRequest().getOperation().getActivate().getAddress().setStreetName(line.getTitular().getAddress().getStreetName());
        request.getSoapRequest().getOperation().getActivate().getAddress().setPropertyNumber(line.getTitular().getAddress().getNum());
        request.getSoapRequest().getOperation().getActivate().getAddress().setFlatName(line.getTitular().getAddress().getFlatName());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por.MsisdnsPortingMaintenanceRequestResponse response = portingLineMMAPIRepository
                .portabilidad(request);

        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (!StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            } else {
                if (line.getShareBonus() != null && !StringUtils.isBlank(bonoIdUnico)) {
                    line.getShareBonus().setIdBonusShare(bonoIdUnico);
                }

                PortLine dto = new PortLine();
                dto.setMsisdns(line.getMsisdns());
                List<PortLine> lineas = null;
                try {
                    lineas = consultaPortabilidades(dto);
                } catch (Exception ex) {
                    LOGGER.error(ex.getMessage(), ex);
                }
                if (lineas == null || lineas.isEmpty()) {
                    try {
                        lineas = consultaPortabilidades(dto);
                    } catch (Exception ex) {
                        LOGGER.error(ex.getMessage(), ex);
                    }
                }

                if (lineas != null && !lineas.isEmpty()) {
                    for (PortLine item : lineas) {
                        if (item.getStatusMasMovil() != null
                                && Constantes.MasMovilStatusLine.PORTABILITY_IN_PROGRESS.equalsIgnoreCase(item.getStatusMasMovil().getPhaseId())) {
                            contratatoId = item.getContract();
                            break;
                        }
                    }
                }
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }
        return contratatoId;
    }

    public List<PortLine> consultaPortabilidades(PortLine linea) throws BusinessException, RuleException {
        List<PortLine> list = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.MsisdnsPortingMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnsPortingMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.LISTPOR.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setPortDetails(factory.createPortDetails());

        if (!StringUtils.isBlank(linea.getFromServiceProvider())) {
            request.getSoapRequest().getOperation().getActivate().getPortDetails().setFromServiceProvider(linea.getFromServiceProvider());
        }

        if (!StringUtils.isBlank(linea.getMsisdns()))
            request.getSoapRequest().getOperation().getActivate().getPortDetails().setFromPhoneNumber(linea.getMsisdns());

        if (!StringUtils.isBlank(linea.getContract())) {
            request.getSoapRequest().getOperation().getActivate().getPortDetails().setContract(linea.getContract());
        }

        if (linea.getTitular() != null && !StringUtils.isBlank(linea.getTitular().getName())) {
            request.getSoapRequest().getOperation().getActivate().getPortDetails().setName(linea.getTitular().getName());
        }

        if (linea.getFromDate() != null) {
            request.getSoapRequest().getOperation().getActivate().getPortDetails().setSinceDate(formatDate.format(linea.getFromDate()));
        }

        if (linea.getToDate() != null) {
            request.getSoapRequest().getOperation().getActivate().getPortDetails().setUntilDate(formatDate.format(linea.getToDate()));
        }

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.MsisdnsPortingMaintenanceRequestResponse response = portingLineMMAPIRepository
                .listadosPortabilidades(request);

        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                list = new ArrayList<>();
                PortLine dto = null;

                if (response.getReturn().getPortabilidades() != null && response.getReturn().getPortabilidades().getSolicitudPortabilidad() != null
                        && !response.getReturn().getPortabilidades().getSolicitudPortabilidad().isEmpty()) {

                    Map<String, Bono> mapBonos = bonosMMService.findAll();
                    for (es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por.MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad item : response
                            .getReturn().getPortabilidades().getSolicitudPortabilidad()) {
                        dto = new PortLine();
                        dto.setMsisdns(item.getFromPhoneNumber());
                        dto.setContract(item.getContract());
                        dto.setFromServiceProvider(item.getFromServiceProvider());
                        try {
                            dto.setCreateDate(formatDate.parse(item.getDate()));
                        } catch (ParseException e) {
                            LOGGER.error(e.getMessage(), e);
                        }
                        dto.setProduct(item.getProductId());
                        if (!StringUtils.isBlank(item.getBonosAlta())) {
                            dto.setBonos(new ArrayList<>());
                            for (String bono : StringUtils.split(item.getBonosAlta(), ";")) {
                                if (!StringUtils.isBlank(bono)) {
                                    dto.getBonos().add(mapBonos.getOrDefault(bono, Bono.builder().id(bono).name(bono).build()));
                                }
                            }
                        }
                        dto.setStatusMasMovil(StatusMasMovil.builder()

                                .phase(item.getFase())

                                .phaseId(item.getIdFase())

                                .subState(item.getSubestado())

                                .subStateId(item.getDescripcion())

                                .build());

                        dto.setTitular(Customer.builder().name(item.getFirstName()).surname(item.getLastName())
                                .secondSurname(item.getSecondLastName()).build());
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

    public PortLine consultaDetallePortabilidad(Line line) throws BusinessException, RuleException {
        PortLine detalle = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.MsisdnsPortingMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnsPortingMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.DETPOR.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setPortDetails(factory.createPortDetails());
        request.getSoapRequest().getOperation().getActivate().getPortDetails().setContract(line.getContract());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por.MsisdnsPortingMaintenanceRequestResponse response = portingLineMMAPIRepository
                .consultaDetallePortabilidad(request);

        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                detalle = new PortLine();
                detalle.setContract(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getContract());

                // tipo cliente particular o empresa, si empres CIF lo sacamos de ahí.
                // detalle.setTipo(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getClientType());

                detalle.setTitular(Customer.builder().fiscalId(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getIdentityValue())

                        .tipoDocumentoFiscal(
                                TipoDocumentoFiscal.of(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getIdentityType()))

                        .name(StringUtils.isBlank(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getCompanyName())
                                ? response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFirstName()
                                : response.getReturn().getPortabilidad().getSolicitudPortabilidad().getCompanyName())

                        .surname(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getLastName())

                        .secondSurname(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getSecondLastName())

                        .contactInformation(ContactInformation.builder()

                                .email(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getEmail())

                                .phone(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getContactPhone())

                                .build())

                        .address(Address.builder()

                                .country(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getCountry())

                                .province(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getPostalTown())

                                .locality(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getLocality())

                                .postalCode(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getPostcode())

                                .streetName(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getStreetName())

                                .num(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getPropertyNumber())

                                .flatName(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFlatName())

                                .build()

                        )

                        .build());

                if (!StringUtils.isBlank(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getDate())) {
                    try {
                        detalle.setRequestDate(formatDate.parse(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getDate()));
                    } catch (ParseException e) {
                        LOGGER.error(e.getMessage(), e);
                    }
                }

                String bonos = response.getReturn().getPortabilidad().getSolicitudPortabilidad().getBonosAlta();
                if (!StringUtils.isBlank(bonos)) {
                    detalle.setBonos(new ArrayList<>());
                    for (String b : StringUtils.split(bonos, ";")) {
                        detalle.getBonos().add(Bono.builder().id(b).name(b).build());
                    }
                }

                detalle.setMsisdns(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFromPhoneNumber());
                detalle.setFromServiceProvider(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFromServiceProvider());
                detalle.setFromIccid(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFromSIMCardNumber());
                detalle.setIccid(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getNewIccid());
                detalle.setProduct(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getProductProfile());

                if (!StringUtils.isBlank(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getPortingDate())) {
                    try {
                        detalle.setPortingDate(formatDate.parse(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getPortingDate()));
                    } catch (ParseException e) {
                        LOGGER.error(e.getMessage(), e);
                    }
                }

                detalle.setStatusMasMovil(StatusMasMovil.builder()

                        .phase(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFase())

                        .phaseId(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getIdFase())

                        .build());

                if (!StringUtils.isBlank(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFromContractType()))
                    detalle.setSimCardType(SimCardType.of(response.getReturn().getPortabilidad().getSolicitudPortabilidad().getFromContractType()));
            } else {
                throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
                        .append(" - ").append(response.getReturn().getActivationCode()).toString());
            }
        } else {
            throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
        }
        return detalle;
    }

    public void cancelPortability(Line line) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.MsisdnsPortingMaintenanceRequest request = null;

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnsPortingMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.CANPOR.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setPortDetails(factory.createPortDetails());
        request.getSoapRequest().getOperation().getActivate().getPortDetails().setContract(line.getContract());

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_can_por.MsisdnsPortingMaintenanceRequestResponse response = portingLineMMAPIRepository
                .cancelarPortabilidad(request);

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
