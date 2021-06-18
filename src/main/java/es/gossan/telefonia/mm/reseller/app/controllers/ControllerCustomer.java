package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Address;
import es.gossan.telefonia.mm.reseller.app.documents.ContactInformation;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.EstadoCliente;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.dto.CountryISOEnum;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.services.CustomerService;
import es.gossan.telefonia.mm.reseller.app.services.LineService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.security.DomainService;

@Controller
@RequestMapping("/customer")
public class ControllerCustomer {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private LineService lineService;
    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;
    @Autowired
    private DomainService domainService;

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
    }

    @RequestMapping("/list")
    public ModelAndView formSearch(Model model) {

        ModelAndView view = new ModelAndView(Constantes.Vistas.CUSTOMER_LIST);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CUSTOMER));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_LIST));
        // view.addObject(Constantes.Atributos.LIST, customerService.find(Customer.builder().build()));
        view.addObject(Constantes.Atributos.CUSTOMER,
                Customer.builder().address(Address.builder().build()).contactInformation(ContactInformation.builder().build()).build());
        return view;
    }

    @RequestMapping("/search")
    public ModelAndView searchRecord(@ModelAttribute Customer customer, Model model) {

        ModelAndView view = new ModelAndView(Constantes.Vistas.CUSTOMER_LIST);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CUSTOMER));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_LIST));
        if (customer.getAddress() == null) {
            customer.setAddress(Address.builder().build());
        }
        if (customer.getContactInformation() == null) {
            customer.setContactInformation(ContactInformation.builder().build());
        }
        view.addObject(Constantes.Atributos.CUSTOMER, customer);
        view.addObject(Constantes.Atributos.LIST, customerService.find(customer));
        return view;
    }

    @GetMapping("/info/{id}")
    public ModelAndView infoCustomer(@PathVariable String id, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.CUSTOMER_INFO);
        Optional<Customer> customer = null;
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CUSTOMER));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_INFO));

        if (!StringUtils.isBlank(id)) {
            try {
                customer = customerService.findById(id);
                if (customer.isPresent()) {
                    view.addObject(Constantes.Atributos.CUSTOMER, customer.get());
                    List<Line> lines = lineService
                            .findActiveOrLastStatus(Line.builder().customer(Customer.builder().id(customer.get().getId()).build()).build());
                    if (lines != null && !lines.isEmpty()) {

                        Collections.sort(lines, (l1, l2) -> {

                            if (l1 == l2)
                                return 0;

                            if (l1.getStatusLine() != l2.getStatusLine()) {

                                if (l1.getStatusLine() != null && l1.getStatusLine().name().equals(StatusLine.CANCEL.name()))
                                    return 1;
                                if (l2.getStatusLine() != null && l2.getStatusLine().name().equals(StatusLine.CANCEL.name()))
                                    return -1;

                                if (l1.getStatusLine() != null && l1.getStatusLine().name().equals(StatusLine.PORTABILITY_REJECTED.name()))
                                    return 1;
                                if (l2.getStatusLine() != null && l2.getStatusLine().name().equals(StatusLine.PORTABILITY_REJECTED.name()))
                                    return -1;

                            }

                            if (l1.getMsisdns() == l2.getMsisdns())
                                return 0;
                            if (StringUtils.isBlank(l1.getMsisdns()))
                                return 1;
                            if (StringUtils.isBlank(l2.getMsisdns()))
                                return -1;
                            return l1.getMsisdns().compareTo(l2.getMsisdns());
                        });

                        final List<Product> products = utilsLineMMAPIService.getProducts(customer.get(), false);

                        lines.stream().filter(l -> !StringUtils.isBlank(l.getProduct())).forEach(item -> {
                            for (Product p : products) {
                                if (p.getId().equalsIgnoreCase(item.getProduct())) {
                                    item.setProduct(p.getName());
                                    break;
                                }
                            }
                        });
                    }
                    view.addObject(Constantes.Atributos.LIST, lines);

                }
            } catch (RuleException e) {
                view.addObject(Constantes.Atributos.MESSAGES,
                        Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
            } catch (BusinessException be) {
                view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR)
                        .message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
            }
        }
        return view;

    }

    @GetMapping("/record")
    public ModelAndView recordInfo(Model model) {
        return recordInfo(null, model);
    }

    @GetMapping("/record/{id}")
    public ModelAndView recordInfo(@PathVariable String id, Model model) {

        Optional<Customer> customer = null;

        if (!StringUtils.isBlank(id)) {
            customer = customerService.findById(id);
        } else {
            customer = Optional.of(Customer.builder().status(EstadoCliente.ACTIVO).address(Address.builder().build())
                    .contactInformation(ContactInformation.builder().build()).build());
        }

        ModelAndView view = new ModelAndView(Constantes.Vistas.CUSTOMER_RECORD);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CUSTOMER));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_RECORD));
        view.addObject(Constantes.Atributos.TIPOS_DOCUMENTOS, customerService.tiposDocumentoFiscal());
        view.addObject(Constantes.Atributos.CUSTOMER, customer
                .orElse(Customer.builder().address(Address.builder().build()).contactInformation(ContactInformation.builder().build()).build()));
        view.addObject(Constantes.Atributos.COUNTRIES, CountryISOEnum.list());
        view.addObject(Constantes.Atributos.DOMAIN, domainService.findAll());
        return view;
    }

    @PostMapping("/record")
    public ModelAndView saveRecord(@ModelAttribute Customer customer, Model model) {
        ModelAndView view = null;
        try {
            customer.setStatus(EstadoCliente.ACTIVO);
            customerService.save(customer);
            view = new ModelAndView(new StringBuilder(Constantes.Redirect.CUSTOMER_INFO).append(customer.getId()).toString());
        } catch (RuleException e) {
            view = new ModelAndView(Constantes.Vistas.CUSTOMER_RECORD);
            view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CUSTOMER));
            view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_RECORD));
            view.addObject(Constantes.Atributos.TIPOS_DOCUMENTOS, customerService.tiposDocumentoFiscal());
            view.addObject(Constantes.Atributos.CUSTOMER, customer);
            view.addObject(Constantes.Atributos.DOMAIN, domainService.findAll());
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException be) {
            view = new ModelAndView(Constantes.Vistas.CUSTOMER_RECORD);
            view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CUSTOMER));
            view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_RECORD));
            view.addObject(Constantes.Atributos.TIPOS_DOCUMENTOS, customerService.tiposDocumentoFiscal());
            view.addObject(Constantes.Atributos.CUSTOMER, customer);
            view.addObject(Constantes.Atributos.DOMAIN, domainService.findAll());
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }

    @PostMapping("/delete/{id}")
    public ModelAndView recordDelete(@PathVariable String id, Model model) {
        ModelAndView view = null;
        try {
            customerService.delete(Customer.builder().id(id).build());
            view = new ModelAndView(Constantes.Redirect.CUSTOMER_LIST);
        } catch (RuleException e) {
            view = recordInfo(id, model);
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException e) {
            view = recordInfo(id, model);
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }
}
