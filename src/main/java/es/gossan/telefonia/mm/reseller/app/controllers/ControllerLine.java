package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.component.view.ViewLineHelper;
import es.gossan.telefonia.mm.reseller.app.component.view.ViewShareBonusHelper;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.services.CustomerService;
import es.gossan.telefonia.mm.reseller.app.services.LineChangeProductService;
import es.gossan.telefonia.mm.reseller.app.services.LineNewService;
import es.gossan.telefonia.mm.reseller.app.services.LineService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@Controller
@RequestMapping("/line")
public class ControllerLine {

    private static final Logger LOGGER = LogManager.getLogger(ControllerLine.class);

    @Autowired
    private ViewLineHelper viewLineHelper;
    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private LineService lineService;
    @Autowired
    private LineNewService lineNewService;
    @Autowired
    private LineChangeProductService lineChangeProductService;
    @Autowired
    private LineMMAPIService lineMMAPIService;
    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private ViewShareBonusHelper viewShareBonusHelper;

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Bono.class, "bonos", new CustomBonoTypeEditor());
    }

    private ModelAndView prepareNewMsisdnView(String id, Line line, List<MessageDTO> messageList) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.NEW_LINE_CREATE);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_NEW_LINE));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_ALTA));
        view.addObject(Constantes.Atributos.LINE, line);

        Optional<Customer> customer = customerService.findById(id);

        if (customer.isPresent()) {
            line.setCustomer(customer.get());
            view.addObject(Constantes.Atributos.CUSTOMER, customer.get());
            List<Product> tarifas = null;
            try {
                tarifas = utilsLineMMAPIService.getProductsVisible(customer.get(), false, Optional.empty());
                view.addObject(Constantes.Atributos.PRODUCTS, tarifas);
            } catch (RuleException e) {
                messageList.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build());
                view.addObject(Constantes.Atributos.MESSAGES, messageList);
            } catch (BusinessException e) {
                LOGGER.error(e.getMessage(), e);
                messageList.add(
                        MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build());
            }

            if (tarifas != null && !tarifas.isEmpty()) {
                Product productDefault = null;
                if (StringUtils.isBlank(line.getProduct())) {
                    productDefault = tarifas.get(0);
                } else {
                    productDefault = tarifas.stream().filter(p -> p.getId().equalsIgnoreCase(line.getProduct())).findFirst().get();
                }
                line.setProduct(productDefault.getId());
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
        }
        view.addObject(Constantes.Atributos.MESSAGES, messageList);
        return view;
    }

    @GetMapping("/create/{id}")
    public ModelAndView prepared(@PathVariable String id, Model model) {
        Line line = new Line();
        line.setCustomer(new Customer());
        line.setBonos(new ArrayList<>());
        return prepareNewMsisdnView(id, line, new ArrayList<>());
    }

    @PostMapping("/create/{id}")
    public ModelAndView create(@PathVariable String id, @ModelAttribute Line line, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineNewService.createLine(line);
            view = new ModelAndView(Constantes.Redirect.CUSTOMER_INFO + id);
        } catch (RuleException re) {
            messageList.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build());
            view = prepareNewMsisdnView(id, line, messageList);
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            messageList.add(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build());
            view = prepareNewMsisdnView(id, line, messageList);
        }

        return view;
    }

    @GetMapping("/record/{id}")
    public ModelAndView recordInfo(@PathVariable String id, @RequestParam Optional<String> aviso, Model model) {
        if (aviso.isPresent()) {
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.INFO)
                    .message(messagesUtils.getMessage(FinalkeyProperties.LINE_STATUS_CHANGE_DO)).build()));
        }
        return viewLineHelper.recordInfo(id, model);
    }

    @GetMapping("/product/{id}")
    public ModelAndView editInfo(@PathVariable String id, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.EDIT_LINE);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE));
        try {
            Optional<Line> line = lineService.findById(id);
            if (line.isPresent()) {
                view.addObject(Constantes.Atributos.SMALL_TITLE,
                        " | " + ((StringUtils.isBlank(line.get().getMsisdns()) ? messagesUtils.getMessage(FinalkeyProperties.LINE_NEW_WAIT_PHONE)
                                : line.get().getMsisdns())));
                view.addObject(Constantes.Atributos.LINE, line.get());
                Optional<Product> activeProduct = Optional.of(new Product());
                activeProduct.get().setId(line.get().getProduct());
                List<Product> tarifas = utilsLineMMAPIService.getProductsVisible(line.get().getCustomer(), false, activeProduct);
                view.addObject(Constantes.Atributos.PRODUCTS, tarifas);
                view.addObject(Constantes.Atributos.SELECTED_PRODUCT, new Product());
                if (tarifas != null && !tarifas.isEmpty()) {
                    for (Product p : tarifas) {
                        if (p.getId().equals(line.get().getProduct())) {
                            view.addObject(Constantes.Atributos.SELECTED_PRODUCT, p);
                            if (Boolean.TRUE.equals(p.getShare())) {
                                viewShareBonusHelper.addListSelectUsedLine(view, line.get(), line.get().getProduct());
                            }
                            break;
                        }
                    }
                }
                if (line.get().getChangeProductDate() != null) {
                    view.addObject(Constantes.Atributos.DATE_CHANGE_PRODUCT, line.get().getChangeProductDate());
                }

                GregorianCalendar gc = new GregorianCalendar();
                gc.add(GregorianCalendar.MONTH, 1);
                gc.set(GregorianCalendar.DAY_OF_MONTH, 1);
                gc.set(GregorianCalendar.HOUR, 0);
                gc.set(GregorianCalendar.MINUTE, 0);
                gc.set(GregorianCalendar.SECOND, 0);
                gc.set(GregorianCalendar.MILLISECOND, 0);
                line.get().setChangeProductDate(gc.getTime());

            }
        } catch (RuleException re) {
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }

    private ModelAndView createProductPostView(Line line, List<MessageDTO> messageList, String shareProduct) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.EDIT_LINE);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE));

        view.addObject(Constantes.Atributos.SMALL_TITLE, " | "
                + ((StringUtils.isBlank(line.getMsisdns()) ? messagesUtils.getMessage(FinalkeyProperties.LINE_NEW_WAIT_PHONE) : line.getMsisdns())));
        view.addObject(Constantes.Atributos.LINE, line);
        try {
            List<Product> tarifas = utilsLineMMAPIService.getProducts(line.getCustomer(), false);
            view.addObject(Constantes.Atributos.PRODUCTS, tarifas);
            view.addObject(Constantes.Atributos.SELECTED_PRODUCT, new Product());
            if (tarifas != null && !tarifas.isEmpty()) {
                for (Product p : tarifas) {
                    if (p.getId().equals(line.getProduct())) {
                        view.addObject(Constantes.Atributos.SELECTED_PRODUCT, p);

                        if (Boolean.TRUE.equals(p.getShare())) {
                            if (line.getShareBonus() != null && !StringUtils.isBlank(line.getShareBonus().getIdBonusShare())) {
                                viewShareBonusHelper.addListSelectUsed(view, line.getCustomer(), shareProduct);
                            } else {
                                viewShareBonusHelper.addListSelectNew(view, shareProduct);
                            }
                        }
                        break;
                    }
                }
            }
            view.addObject(Constantes.Atributos.MESSAGES, messageList);
        } catch (RuleException re) {
            List<MessageDTO> list = new ArrayList<MessageDTO>(messageList);
            list.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build());
            view.addObject(Constantes.Atributos.MESSAGES, list);
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            List<MessageDTO> list = new ArrayList<MessageDTO>(messageList);
            list.add(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build());
            view.addObject(Constantes.Atributos.MESSAGES, list);
        }
        return view;
    }

    @PostMapping("/product/{id}")
    public ModelAndView editUpdate(@PathVariable String id, @ModelAttribute Line line, Model model) {
        ModelAndView view = null;
        Optional<Line> entity = null;
        try {
            entity = lineService.findById(line.getId());
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage(), ex);
        }
        try {
            entity.get().setProduct(line.getProduct());
            entity.get().setBonos(line.getBonos());
            entity.get().setChangeProductDate(line.getChangeProductDate());
            entity.get().setShareBonus(line.getShareBonus());
            lineChangeProductService.update(line);
            view = new ModelAndView(Constantes.Redirect.CUSTOMER_INFO + entity.get().getCustomer().getId());
        } catch (RuleException re) {
            view = createProductPostView(entity.get(),
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()), line.getProduct());
        } catch (BusinessException ex) {
            // view = editInfo(id, model);
            LOGGER.error(ex.getMessage(), ex);
            view = createProductPostView(entity.get(), Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()),
                    line.getProduct());
        }

        return view;
    }

    @GetMapping("/list")
    public ModelAndView preparedSearch(Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.LINE_LIST);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_LIST));
        view.addObject(Constantes.Atributos.LINE, Line.builder().customer(Customer.builder().build()).build());
        return view;
    }

    @RequestMapping("/search")
    public ModelAndView searchRecord(@ModelAttribute Line line, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.LINE_LIST);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_LIST));

        if (line.getCustomer() == null)
            line.setCustomer(new Customer());
        view.addObject(Constantes.Atributos.LINE, line);
        try {
            view.addObject(Constantes.Atributos.LIST, lineService.find(line));
        } catch (RuleException e) {
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException be) {
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }

    @GetMapping("/detail/{id}")
    public ModelAndView detailLine(@PathVariable String id, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.LINE_DETAIL);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE_DETAIL));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_INFO));
        try {
            Optional<Line> line = lineService.findById(id);
            if (line.isPresent()) {
                view.addObject(Constantes.Atributos.CUSTOMER, line.get().getCustomer());
                List<MasMovilLine> listLine = lineMMAPIService.findLineDTO(line.get());
                if (listLine != null && !listLine.isEmpty()) {
                    MasMovilLine mml = listLine.get(0);
                    mml.setId(id);
                    view.addObject(Constantes.Atributos.LINE, mml);
                }
            }
        } catch (RuleException e) {
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException be) {
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }

    @GetMapping(value = "/status-detail/{id}", produces = "application/json")
    @ResponseBody
    public MasMovilLine statusLine(@PathVariable String id, Model model) {
        MasMovilLine masMovilLine = null;
        try {
            Optional<Line> line = lineService.findById(id);
            if (line.isPresent()) {
                List<MasMovilLine> listLine = lineMMAPIService.findLineDTO(line.get());
                if (listLine != null && !listLine.isEmpty()) {
                    masMovilLine = listLine.get(0);
                }
            }
        } catch (RuleException | BusinessException e) {
            LOGGER.error(e.getMessage(), e);
        }
        return masMovilLine;
    }

    @PostMapping("/cancel/{id}")
    public ModelAndView cancel(@PathVariable String id, Model model) {
        ModelAndView view = null;
        try {
            Optional<Line> line = lineService.findById(id);
            if (line.isPresent()) {
                line.get().setStatusLine(StatusLine.CANCEL);
                lineService.save(line.get());
            }
            view = new ModelAndView(Constantes.Redirect.CUSTOMER_INFO + line.get().getCustomer().getId());
        } catch (RuleException e) {
            view = viewLineHelper.recordInfo(id, model);
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        } catch (BusinessException be) {
            view = viewLineHelper.recordInfo(id, model);
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }

}
