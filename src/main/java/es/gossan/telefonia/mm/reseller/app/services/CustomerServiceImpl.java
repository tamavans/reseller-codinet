package es.gossan.telefonia.mm.reseller.app.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.validation.constraints.NotEmpty;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.validator.internal.constraintvalidators.bv.EmailValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.EstadoCliente;
import es.gossan.telefonia.mm.reseller.app.documents.TipoDocumentoFiscal;
import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.dto.CountryISOEnum;
import es.gossan.telefonia.mm.reseller.app.repositories.CustomerRepository;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.CustomerMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthenticationService;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthoritiesEnum;

@Service
public class CustomerServiceImpl implements CustomerService {

    private static final int FLATNAME_MAX = 100;
    private static final int NUM_MAX = 20;
    private static final int STREET_MAX = 100;
    private static final int PHONE_MAX = 21;
    private static final int MOBILE_MAX = 21;
    private static final int FAX_MAX = 21;
    private static final int EMAIL_MAX = 100;
    private static final int PERSONA_CONTACTO_MAX = 50;
    private static final int FISCAL_ID_MAX = 15;
    private static final int MAX_CLIENTE = 50;
    private static final int MAX_SURNAME = 50;
    private static final int MAX_SECOND_SURNAME = 50;

    @NotEmpty
    @Value("${app.reseller.customer.disconnected.mail}")
    private String disconnectedMail;
    @NotEmpty
    @Value("${app.reseller.customer.disconnected.mail.template}")
    private String disconnectedMailTemplate;
    @NotEmpty
    @Value("${app.reseller.customer.disconnected.mail.subject}")
    private String disconnectedMailSubject;

    @Autowired
    private MailService mailService;
    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CustomerMMAPIService customerMMAPIService;
    @Autowired
    private AuthenticationService authenticationService;

    @Override
    public List<String> tiposDocumentoFiscal() {
        List<String> tiposDocumentos = new ArrayList<String>();
        for (TipoDocumentoFiscal tipo : TipoDocumentoFiscal.values()) {
            if (!tipo.equals(TipoDocumentoFiscal.NO_DEF))
                tiposDocumentos.add(tipo.name());
        }
        return tiposDocumentos;
    }

    @Override
    public Optional<Customer> findById(String id) throws RuleException {
        if (StringUtils.isBlank(id))
            return Optional.empty();
        Optional<Customer> customer = customerRepository.findById(id);
        if (!authenticationService.hasPermission(AuthoritiesEnum.ADMIN)) {
            customer.ifPresent(c -> {
                Domain domain = authenticationService.domain()
                        .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_VOLVER_INICIAR_SESION)));
                if (!c.getDomain().getId().equals(domain.getId())) {
                    throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
                }
            });
        }
        return customer;
    }

    @Override
    public Optional<Customer> findByIdNoDomain(String id) throws RuleException {
        if (StringUtils.isBlank(id))
            return Optional.empty();
        Optional<Customer> customer = customerRepository.findById(id);

        return customer;
    }

    @Override
    public Optional<Customer> findByRefNoDomain(String ref) throws RuleException {
        List<Customer> list = customerRepository
                .findAll(Example.of(Customer.builder().refClienteMasMovil(ref).build(), ExampleMatcher.matchingAll().withIgnoreCase()));

        return list != null && !list.isEmpty() ? Optional.of(list.get(0)) : Optional.empty();
    }

    @Override
    public List<Customer> find(Customer customer) throws RuleException {
        if (!authenticationService.hasPermission(AuthoritiesEnum.ADMIN)) {
            customer.setDomain(authenticationService.domain()
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_VOLVER_INICIAR_SESION))));
        }
        return customerRepository.findAll(Example.of(customer, ExampleMatcher.matchingAll().withIgnoreCase()));
    }

    private void validateCustomer(Customer customer) throws RuleException {

        if (customer == null) {
            // los datos del cliente son obligatorios
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_EMPTY));
        }

        if (StringUtils.isBlank(customer.getName())) {
            // el nombre es obligatorio
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_NAME_EMPTY));
        }

        if (customer.getName().length() > MAX_CLIENTE) {
            // el nombre no pude superar
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_NAME_SIZE, MAX_CLIENTE));
        }

        if (!StringUtils.isBlank(customer.getSurname()) && customer.getSurname().length() > MAX_SURNAME) {
            // el nombre no pude superar
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_SURNAME_SIZE, MAX_SURNAME));
        }

        if (!StringUtils.isBlank(customer.getSecondSurname()) && customer.getSecondSurname().length() > MAX_SECOND_SURNAME) {
            // el nombre no pude superar
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_SECOND_SURNAME_SIZE, MAX_SECOND_SURNAME));
        }

        if (customer.getTipoDocumentoFiscal() == null) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_TYPE_DOC_EMPTY));
        }

        if (StringUtils.isBlank(customer.getFiscalId())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_FISCAL_ID_EMPTY));
        }

        if (customer.getFiscalId().length() > FISCAL_ID_MAX) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_FISCAL_ID_EMPTY, FISCAL_ID_MAX));
        }

        if (customer.getTipoDocumentoFiscal() == TipoDocumentoFiscal.CIF && !ValidateFiscalId.instance.validateCIF(customer.getFiscalId())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_FISCAL_ID_EMPTY));
        }
        if (customer.getTipoDocumentoFiscal() == TipoDocumentoFiscal.NIF && !ValidateFiscalId.instance.validarNIF(customer.getFiscalId())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_FISCAL_ID_EMPTY));
        }
        if (customer.getTipoDocumentoFiscal() == TipoDocumentoFiscal.NIE && !ValidateFiscalId.instance.validarNIE(customer.getFiscalId())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_FISCAL_ID_EMPTY));
        }

        if (customer.getContactInformation() != null) {

            if (!StringUtils.isBlank(customer.getContactInformation().getName())
                    && customer.getContactInformation().getName().length() > PERSONA_CONTACTO_MAX) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_CONTACT_NAME_SIZE, PERSONA_CONTACTO_MAX));
            }

            if (!StringUtils.isBlank(customer.getContactInformation().getEmail())
                    && customer.getContactInformation().getEmail().length() > EMAIL_MAX) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_EMAIL_SIZE, EMAIL_MAX));
            }

            if (!new EmailValidator().isValid(customer.getContactInformation().getEmail(), null)) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_EMAIL_SIZE, EMAIL_MAX));
            }
            if (!StringUtils.isBlank(customer.getContactInformation().getFax()) && customer.getContactInformation().getFax().length() > FAX_MAX) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_FAX_SIZE, FAX_MAX));
            }

            if (!StringUtils.isBlank(customer.getContactInformation().getMobile())
                    && customer.getContactInformation().getMobile().length() > MOBILE_MAX) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_MOBILE_SIZE, MOBILE_MAX));
            }

            if (!StringUtils.isBlank(customer.getContactInformation().getPhone())
                    && customer.getContactInformation().getPhone().length() > PHONE_MAX) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_PHONE_SIZE, PHONE_MAX));
            }
        }

        if (customer.getAddress() == null) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_ADDRESS_EMPTY));
        }
        if (StringUtils.isBlank(customer.getAddress().getStreetName())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_ADDRESS_STREET_EMPTY));
        }

        if (customer.getAddress().getStreetName().length() > STREET_MAX) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_ADDRESS_STREET_SIZE, STREET_MAX));
        }

        if (StringUtils.isBlank(customer.getAddress().getNum())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_ADDRESS_NUM_EMPTY));
        }

        if (customer.getAddress().getNum().length() > NUM_MAX) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_ADDRESS_NUM_SIZE, NUM_MAX));
        }

        // if (StringUtils.isBlank(customer.getAddress().getFlatName())) {
        // throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_ADDRESS_FLATNAME_EMPTY));
        // }

        if (!StringUtils.isBlank(customer.getAddress().getFlatName()) && customer.getAddress().getFlatName().length() > FLATNAME_MAX) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.CUSTOMER_RULE_ADDRESS_FLATNAME_SIZE, FLATNAME_MAX));
        }
    }

    private Customer setUpCustomer(Customer customer) throws RuleException {
        if (StringUtils.isBlank(customer.getId())) {
            customer.setId(null);
            customer.setStatus(EstadoCliente.ACTIVO);
            customer.setDomain(authenticationService.domain()
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_VOLVER_INICIAR_SESION))));
        } else {
            Customer original = customerRepository.findById(customer.getId())
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND)));
            original.setAddress(customer.getAddress());
            original.setContactInformation(customer.getContactInformation());
            original.setFiscalId(customer.getFiscalId());
            original.setName(customer.getName());
            original.setSurname(customer.getSurname());
            original.setSecondSurname(customer.getSecondSurname());
            original.setTipoDocumentoFiscal(customer.getTipoDocumentoFiscal());
            original.setNationality(customer.getNationality());
            customer = original;
        }

        customer.getAddress().setCountry(CountryISOEnum.ESP.getAlpha2());

        return customer;
    }

    private void saveInMasMovil(Customer customer) throws BusinessException, RuleException {
        if (StringUtils.isBlank(customer.getId())) {
            Customer saved = customerMMAPIService.create(customer);
            customer.setRefClienteMasMovil(saved.getRefClienteMasMovil());
        } else {
            customerMMAPIService.update(customer);
        }
    }

    @Override
    public void save(Customer customer) throws BusinessException, RuleException {
        validateCustomer(customer);
        customer = setUpCustomer(customer);
        saveInMasMovil(customer);
        customerRepository.save(customer);
    }

    private Customer recoveryCustomer(Customer customer) throws RuleException {
        if (StringUtils.isBlank(customer.getId()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        return customerRepository.findById(customer.getId())
                .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND)));
    }

    private void noticeDelete(Customer customer) throws RuleException {
        Map<String, Object> map = new HashMap<String, Object>();
        map.put("customer", customer);
        mailService.sendMessage(disconnectedMailTemplate, disconnectedMail, disconnectedMailSubject, map);
        customer.setStatus(EstadoCliente.BAJA_SOLICITADA);
        customerRepository.save(customer);
    }

    private void processDelete(Customer customer) throws BusinessException, RuleException {
        // customerMMAPIService.delete(customer);
        // customerRepository.delete(customer);
        customer.setStatus(EstadoCliente.BAJA);
        customerRepository.save(customer);
    }

    @Override
    public void delete(Customer customer) throws BusinessException, RuleException {
        customer = recoveryCustomer(customer);
        if (authenticationService.hasPermission(AuthoritiesEnum.DELETE_CUSTOMER)) {
            processDelete(customer);
        } else {
            noticeDelete(customer);
        }
    }

}
