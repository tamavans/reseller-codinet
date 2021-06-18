package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessErrorCode;
import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Address;
import es.gossan.telefonia.mm.reseller.app.documents.ContactInformation;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.EstadoCliente;
import es.gossan.telefonia.mm.reseller.app.documents.TipoDocumentoFiscal;
import es.gossan.telefonia.mm.reseller.app.documents.security.ConnectionData;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.CustomerMMAPIRepository;
import es.gossan.telefonia.mm.reseller.it.movil.OperationMasMovil;

@Service("customerMMAPIService")
@Profile("server")
public class CustomerMMAPIServiceImpl extends MasMovilBasicBusiness implements CustomerMMAPIService {

    private static final Logger LOGGER = LogManager.getLogger(CustomerMMAPIRepository.class);

    @Autowired
    private CustomerMMAPIRepository customerMMAPIRepository;
    private SimpleDateFormat dateFormat = null;

    public CustomerMMAPIServiceImpl() {
        dateFormat = new SimpleDateFormat(Constantes.DateFormat.MM_DATE);
    }

    @Override
    public Customer create(Customer customer) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.customers_new.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.customers_new.ObjectFactory();
        es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomerMaintenanceRequest requestCustomer = factory
                .createCableCustomerMaintenanceRequest();

        ConnectionData connectionData = getConnectionData();
        requestCustomer.setSoapRequest(factory.createSoapRequest());
        requestCustomer.getSoapRequest().setOperation(factory.createOperation());
        requestCustomer.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());

        requestCustomer.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());

        if (customer.getDomain() != null && customer.getDomain().getConnectionData() != null) {
            if (!StringUtils.isBlank(customer.getDomain().getConnectionData().getBranchId()))
                requestCustomer.getSoapRequest().getOperation().getInstruction().setBranchId(customer.getDomain().getConnectionData().getBranchId());
            if (!StringUtils.isBlank(customer.getDomain().getConnectionData().getPosId()))
                requestCustomer.getSoapRequest().getOperation().getInstruction().setPosId(customer.getDomain().getConnectionData().getPosId());
        }

        requestCustomer.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.NEW.name());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        requestCustomer.getSoapRequest().getOperation().setActivate(factory.createActivate());
        requestCustomer.getSoapRequest().getOperation().getActivate().setAddress(factory.createAddress());
        requestCustomer.getSoapRequest().getOperation().getActivate().setBankDetails(factory.createBankDetails());
        requestCustomer.getSoapRequest().getOperation().getActivate().setContact(factory.createContact());
        requestCustomer.getSoapRequest().getOperation().getActivate().setIndividualDetails(factory.createIndividualDetails());
        requestCustomer.getSoapRequest().getOperation().getActivate().setServices(factory.createServices());

        // individual details
        requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails()
                .setIdentityType(customer.getTipoDocumentoFiscal().name());
        requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().setIdentityValue(customer.getFiscalId());
        if (TipoDocumentoFiscal.CIF.name()
                .equals(requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().getIdentityType()))
            requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().setCompanyName(customer.getName());
        else {
            StringBuilder sbuild = new StringBuilder(customer.getName());
            if (!StringUtils.isBlank(customer.getSurname()))
                sbuild.append(" ").append(customer.getSurname());
            if (!StringUtils.isBlank(customer.getSecondSurname()))
                sbuild.append(" ").append(customer.getSecondSurname());
            requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().setName(sbuild.toString());
        }
        // Contact
        if (customer.getContactInformation() != null) {
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactEmail(customer.getContactInformation().getEmail());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactPhone(customer.getContactInformation().getPhone());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactMobile(customer.getContactInformation().getMobile());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactFax(customer.getContactInformation().getFax());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactName(customer.getContactInformation().getName());
        }

        // Address
        if (customer.getAddress() != null) {
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setCountry(customer.getAddress().getCountry());
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress()
                    .setPostalTown(org.apache.commons.lang3.StringUtils.substring(customer.getAddress().getPostalCode(), 0, 2));
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setLocality(customer.getAddress().getLocality());
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setPostcode(customer.getAddress().getPostalCode());
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setStreetName(customer.getAddress().getStreetName());
        }

        // bank
        if (customer.getBankInformation() != null) {
            requestCustomer.getSoapRequest().getOperation().getActivate().getBankDetails()
                    .setHolderName(customer.getBankInformation().getHolderAccount());
            requestCustomer.getSoapRequest().getOperation().getActivate().getBankDetails()
                    .setBankAccountName(customer.getBankInformation().getBankName());
            requestCustomer.getSoapRequest().getOperation().getActivate().getBankDetails().setBankCode(customer.getBankInformation().getBankCode());
            requestCustomer.getSoapRequest().getOperation().getActivate().getBankDetails()
                    .setBranchCode(customer.getBankInformation().getBranchCode());
            requestCustomer.getSoapRequest().getOperation().getActivate().getBankDetails()
                    .setCheckDigit(customer.getBankInformation().getCheckDigit());
            requestCustomer.getSoapRequest().getOperation().getActivate().getBankDetails()
                    .setBankAccountNumber(customer.getBankInformation().getBankAccountNumber());
        }

        // sevices no

        es.gossan.telefonia.mm.reseller.it.movil.customers_new.CableCustomerMaintenanceRequestResponse response = customerMMAPIRepository
                .create(requestCustomer);

        if (response != null) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                customer.setRefClienteMasMovil(response.getReturn().getCustomerId());
            } else {
                throw new RuleException(new StringBuilder().append(response.getReturn().getActivateDescription()).append(" - ")
                        .append(response.getReturn().getActivationCode()).toString());
            }

        } else {
            throw new BusinessException("Error", BusinessErrorCode.INTEGRACION_MASMOVIL);
        }

        return customer;
    }

    @Override
    public List<Customer> find(Customer customer) throws BusinessException, RuleException {
        List<Customer> list = null;
        es.gossan.telefonia.mm.reseller.it.movil.customers_find.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.customers_find.ObjectFactory();
        es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomerMaintenanceRequest requestCustomer = factory
                .createCableCustomerMaintenanceRequest();
        es.gossan.telefonia.mm.reseller.it.movil.customers_find.CableCustomerMaintenanceRequestResponse response = null;

        ConnectionData connectionData = getConnectionData();
        requestCustomer.setSoapRequest(factory.createSoapRequest());
        requestCustomer.getSoapRequest().setOperation(factory.createOperation());
        requestCustomer.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.FIND.name());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        if (!StringUtils.isBlank(customer.getRefClienteMasMovil())) {
            requestCustomer.getSoapRequest().getOperation().getInstruction().setRefCustomerId(customer.getRefClienteMasMovil());
        }

        requestCustomer.getSoapRequest().getOperation().setFind(factory.createFind());
        if (customer.getActivateDate() != null)
            requestCustomer.getSoapRequest().getOperation().getFind()
                    .setActivateDate(new SimpleDateFormat(Constantes.DateFormat.MM_DATE).format(customer.getActivateDate()));

        if (!StringUtils.isBlank(customer.getFiscalId()))
            requestCustomer.getSoapRequest().getOperation().getFind().setFindName(customer.getFiscalId());
        else if (!StringUtils.isBlank(customer.getName()))
            requestCustomer.getSoapRequest().getOperation().getFind().setFindName(customer.getName());

        if (customer.getContactInformation() != null && !StringUtils.isBlank(customer.getContactInformation().getPhone()))
            requestCustomer.getSoapRequest().getOperation().getFind().setPhone(customer.getContactInformation().getPhone());

        if (customer.getStatus() != null)
            requestCustomer.getSoapRequest().getOperation().getFind().setStatus(customer.getStatus().getCode());

        response = customerMMAPIRepository.find(requestCustomer);

        if (response.getReturn() != null) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                if (response.getReturn().getClientsList() != null && response.getReturn().getClientsList().getClient() != null
                        && !response.getReturn().getClientsList().getClient().isEmpty()) {

                    list = response.getReturn().getClientsList().getClient().stream().map(sourceCustomer -> {

                        Customer targetCustomer = Customer.builder()

                                .refClienteMasMovil(sourceCustomer.getRefCustomerId())

                                .name(sourceCustomer.getName())

                                .fiscalId(sourceCustomer.getIdentityValue())

                                .contactInformation(ContactInformation.builder()

                                        .phone(sourceCustomer.getContactPhone())

                                        .fax(sourceCustomer.getContactFax())

                                        .mobile(sourceCustomer.getContactMobile())

                                        .email(sourceCustomer.getContactEmail())

                                        .build())

                                .address(Address.builder().province(sourceCustomer.getPostalTown())

                                        .postalCode(sourceCustomer.getPostcode())

                                        .locality(sourceCustomer.getLocality())

                                        .streetName(sourceCustomer.getStreetName())

                                        .build())

                                .status(EstadoCliente.of(sourceCustomer.getStatus()).get())

                                .build();

                        try {
                            targetCustomer.setActivateDate(dateFormat.parse(sourceCustomer.getActivateDate()));
                        } catch (Exception ex) {
                            LOGGER.warn(ex.getMessage(), ex);
                            targetCustomer.setActivateDate(null);
                        }

                        // data.setDefaultPlanTarif(item.getDefaultTariffPlan());
                        return targetCustomer;
                    }).collect(Collectors.toList());

                }
            } else {
                if (!StringUtils.equalsIgnoreCase("FIND-ERR-003", response.getReturn().getActivationCode())) {
                    throw new RuleException(new StringBuilder().append(response.getReturn().getActivateDescription()).append(" - ")
                            .append(response.getReturn().getActivationCode()).toString());
                }
            }
        }

        return list;
    }

    @Override
    public void update(Customer customer) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.customers_update.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.customers_update.ObjectFactory();
        es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomerMaintenanceRequest requestCustomer = factory
                .createCableCustomerMaintenanceRequest();

        ConnectionData connectionData = getConnectionData();
        requestCustomer.setSoapRequest(factory.createSoapRequest());
        requestCustomer.getSoapRequest().setOperation(factory.createOperation());
        requestCustomer.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.UPDATE.name());
        requestCustomer.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        requestCustomer.getSoapRequest().getOperation().getInstruction().setRefCustomerId(customer.getRefClienteMasMovil());

        requestCustomer.getSoapRequest().getOperation().setActivate(factory.createActivate());
        requestCustomer.getSoapRequest().getOperation().getActivate().setAddress(factory.createAddress());
        requestCustomer.getSoapRequest().getOperation().getActivate().setBankDetails(factory.createBankDetails());
        requestCustomer.getSoapRequest().getOperation().getActivate().setContact(factory.createContact());
        requestCustomer.getSoapRequest().getOperation().getActivate().setIndividualDetails(factory.createIndividualDetails());

        // individual details
        requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails()
                .setIdentityType(customer.getTipoDocumentoFiscal().name());
        requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().setIdentityValue(customer.getFiscalId());
        if (TipoDocumentoFiscal.CIF.name()
                .equals(requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().getIdentityType()))
            requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().setCompanyName(customer.getName());
        else {
            StringBuilder sbuild = new StringBuilder(customer.getName());
            if (!StringUtils.isBlank(customer.getSurname()))
                sbuild.append(" ").append(customer.getSurname());
            if (!StringUtils.isBlank(customer.getSecondSurname()))
                sbuild.append(" ").append(customer.getSecondSurname());
            requestCustomer.getSoapRequest().getOperation().getActivate().getIndividualDetails().setName(sbuild.toString());
        }
        // Contact
        if (customer.getContactInformation() != null) {
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactName(customer.getContactInformation().getName());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactEmail(customer.getContactInformation().getEmail());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactPhone(customer.getContactInformation().getPhone());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactMobile(customer.getContactInformation().getMobile());
            requestCustomer.getSoapRequest().getOperation().getActivate().getContact().setContactFax(customer.getContactInformation().getFax());
        }

        // Address
        if (customer.getAddress() != null) {
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setCountry(customer.getAddress().getCountry());
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress()
                    .setPostalTown(org.apache.commons.lang3.StringUtils.substring(customer.getAddress().getPostalCode(), 0, 2));
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setLocality(customer.getAddress().getLocality());
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setPostcode(customer.getAddress().getPostalCode());
            requestCustomer.getSoapRequest().getOperation().getActivate().getAddress().setStreetName(customer.getAddress().getStreetName());
        }
        // bank
        // no info....

        // sevices no

        es.gossan.telefonia.mm.reseller.it.movil.customers_update.CableCustomerMaintenanceRequestResponse response = customerMMAPIRepository
                .update(requestCustomer);

        if (response != null) {
            if (!StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                throw new RuleException(new StringBuilder().append(response.getReturn().getActivateDescription()).append(" - ")
                        .append(response.getReturn().getActivationCode()).toString());
            }

        } else {
            throw new BusinessException("Error respuesta null", BusinessErrorCode.INTEGRACION_MASMOVIL);
        }
    }

    @Override
    public void delete(Customer customer) throws BusinessException, RuleException {
        es.gossan.telefonia.mm.reseller.it.movil.customers_delete.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.customers_delete.ObjectFactory();
        es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomerMaintenanceRequest soapCustomer = factory
                .createCableCustomerMaintenanceRequest();

        ConnectionData connectionData = getConnectionData();
        soapCustomer.setSoapRequest(factory.createSoapRequest());
        soapCustomer.getSoapRequest().setOperation(factory.createOperation());
        soapCustomer.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        soapCustomer.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        soapCustomer.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        soapCustomer.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        soapCustomer.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        soapCustomer.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        soapCustomer.getSoapRequest().getOperation().getInstruction().setOperationType(OperationMasMovil.DELETE.name());
        soapCustomer.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());

        soapCustomer.getSoapRequest().getOperation().getInstruction().setRefCustomerId(customer.getRefClienteMasMovil());

        es.gossan.telefonia.mm.reseller.it.movil.customers_delete.CableCustomerMaintenanceRequestResponse response = customerMMAPIRepository
                .delete(soapCustomer);

        if (response != null) {
            if (!StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                throw new RuleException(new StringBuilder().append(response.getReturn().getActivateDescription()).append(" - ")
                        .append(response.getReturn().getActivationCode()).toString());
            }

        } else {
            throw new BusinessException("Error respuesta null", BusinessErrorCode.INTEGRACION_MASMOVIL);
        }
    }

    protected String getTime() {
        return new SimpleDateFormat(Constantes.DateFormat.MM_DATE_TIME).format(new Date());
    }

    protected String getTransactionId() {
        return String.valueOf(System.currentTimeMillis());
    }
}
