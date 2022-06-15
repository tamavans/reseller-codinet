package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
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
import es.gossan.telefonia.mm.reseller.app.component.view.ViewLineHelper;
import es.gossan.telefonia.mm.reseller.app.component.view.ViewShareBonusHelper;
import es.gossan.telefonia.mm.reseller.app.documents.Address;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.PortLine;
import es.gossan.telefonia.mm.reseller.app.dto.CountryISOEnum;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.services.CustomerService;
import es.gossan.telefonia.mm.reseller.app.services.LinePortService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.PortingLineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@Controller
@RequestMapping("/line/port")
public class ControllerPortability {

    private static final Logger LOGGER = LogManager.getLogger(ControllerPortability.class);

    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private LinePortService linePortService;
    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;
    @Autowired
    private PortingLineMMAPIService portingLineMMAPIService;
    @Autowired
    private ViewShareBonusHelper viewShareBonusHelper;
    @Autowired
    private ViewLineHelper viewLineHelper;

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Bono.class, "bonos", new CustomBonoTypeEditor());
    }

    @GetMapping("/list")
    public ModelAndView formSearch(Model model) {

        ModelAndView view = new ModelAndView(Constantes.Vistas.PORTABILITY_LIST);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_PORT));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_LIST));
        PortLine portLine = new PortLine();
        portLine.setTitular(new Customer());
        view.addObject(Constantes.Atributos.LINE, portLine);
        try {
            view.addObject(Constantes.Atributos.OPERATORS, portingLineMMAPIService.getOperators(Customer.builder().refClienteMasMovil("98").build()));
        } catch (RuleException e) {
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException e) {
            LOGGER.error(e.getMessage(), e);
        }
        return view;
    }

    @GetMapping("/detail/{contract}")
    public ModelAndView detail(@PathVariable String contract, Model model) {

        ModelAndView view = new ModelAndView(Constantes.Vistas.PORTABILITY_DETAIL);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_PORT));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_DETAIL));
        try {
            view.addObject(Constantes.Atributos.LINE, portingLineMMAPIService.consultaDetallePortabilidad(Line.builder().contract(contract).build()));
        } catch (RuleException e) {
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException e) {
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
            LOGGER.error(e.getMessage(), e);
        }
        return view;
    }

    @PostMapping("/list")
    public ModelAndView searchRecord(@ModelAttribute PortLine line, Model model) {

        ModelAndView view = formSearch(model);
        view.addObject(Constantes.Atributos.LINE, line);
        try {
            // view.addObject(Constantes.Atributos.LIST, portingLineMMAPIService.consultaPortabilidades(line));
            view.addObject(Constantes.Atributos.LIST, linePortService.findPortabilities(line));
        } catch (RuleException e) {
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException e) {
            LOGGER.error(e.getMessage(), e);
        }
        return view;
    }

    @GetMapping("/create/{id}")
    public ModelAndView prepared(@PathVariable String id, Model model) {
        PortLine portLine = new PortLine();
        portLine.setCustomerIsTitular(Boolean.TRUE);
        portLine.setTitular(Customer.builder().address(new Address()).build());
        return prepareCreateView(id, portLine, new ArrayList<>());
    }

    private ModelAndView prepareCreateView(String id, PortLine line, List<MessageDTO> messageList) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.PORTABILITY_CREATE);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_PORT));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_ALTA));
        view.addObject(Constantes.Atributos.LINE, line);
        view.addObject(Constantes.Atributos.TIPOS_DOCUMENTOS, customerService.tiposDocumentoFiscal());

        Optional<Customer> customer = customerService.findById(id);

        if (customer.isPresent()) {
            line.setCustomer(customer.get());
            view.addObject(Constantes.Atributos.CUSTOMER, customer.get());
            List<Product> tarifas = null;
            try {
                tarifas = utilsLineMMAPIService.getProductsVisible(customer.get(), true, Optional.empty());
                view.addObject(Constantes.Atributos.PRODUCTS, tarifas);

                view.addObject(Constantes.Atributos.COUNTRIES, CountryISOEnum.list());
            } catch (RuleException e) {
                messageList.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build());
                view.addObject(Constantes.Atributos.MESSAGES, messageList);
            } catch (BusinessException e) {
                LOGGER.error(e.getMessage(), e);
                messageList.add(
                        MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build());
            }

            if (tarifas != null && !tarifas.isEmpty()) {
                Product productDefault = tarifas.get(0);
                if (!StringUtils.isBlank(line.getProduct())) {
                    for (Product p : tarifas) {
                        if (line.getProduct().equals(p.getId())) {
                            productDefault = p;
                            break;
                        }
                    }
                } else {
                    line.setProduct(productDefault.getId());
                }
                view.addObject(Constantes.Atributos.SELECTED_PRODUCT, productDefault);

                if (Boolean.TRUE.equals(productDefault.getShare())) {
                    if (line.getShareBonus() != null && !StringUtils.isBlank(line.getShareBonus().getIdBonusShare())) {
                        viewShareBonusHelper.addListSelectUsed(view, line.getCustomer(), line.getProduct());
                    } else {
                        viewShareBonusHelper.addListSelectNew(view, line.getProduct());
                    }
                }
            } else {
                view.addObject(Constantes.Atributos.SELECTED_PRODUCT, new Product());
            }

            try {
                view.addObject(Constantes.Atributos.OPERATORS, portingLineMMAPIService.getOperators(customer.get()));
            } catch (RuleException e) {
                messageList.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build());
                view.addObject(Constantes.Atributos.MESSAGES, messageList);
            } catch (BusinessException e) {
                LOGGER.error(e.getMessage(), e);
                messageList.add(
                        MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build());
            }
        }

        view.addObject(Constantes.Atributos.MESSAGES, messageList);

        return view;
    }

    @PostMapping("/create/{id}")
    public ModelAndView create(@PathVariable String id, @ModelAttribute PortLine line, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            linePortService.portLine(line);
            view = new ModelAndView(Constantes.Redirect.CUSTOMER_INFO + id);
        } catch (RuleException re) {
            messageList.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build());
            view = prepareCreateView(id, line, messageList);
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            messageList.add(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build());
            view = prepareCreateView(id, line, messageList);
        }

        return view;
    }

    @PostMapping("/cancel/{id}")
    public ModelAndView cancelPort(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            linePortService.cancelPortability(Line.builder().id(id).build());
            view = new ModelAndView(
                    new StringBuilder(Constantes.Redirect.LINE_RECORD).append(id).append(Constantes.Params.AVISO_OP_COMPLETADA).toString());

        } catch (RuleException re) {
            messageList.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build());
            view = viewLineHelper.recordInfo(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES, messageList);
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            messageList.add(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build());
            view = viewLineHelper.recordInfo(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES, messageList);
        }
        return view;
    }
}
