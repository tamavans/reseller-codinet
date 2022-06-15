package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.TypeShareBonus;
import es.gossan.telefonia.mm.reseller.app.services.CustomerService;
import es.gossan.telefonia.mm.reseller.app.services.LineShareBonusService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@Controller
@RequestMapping("/line/form-bonus")
public class ControllerLineBonus {

    private static final Logger LOGGER = LogManager.getLogger(ControllerLineBonus.class);

    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private MessagesUtils messagesUtils;
    @Autowired
    private LineShareBonusService lineShareBonusService;

    @RequestMapping(value = "/{customerId}/{product}", method = RequestMethod.GET)
    public String getBonus(@PathVariable String customerId, @PathVariable String product, Model model) {
        String view = Constantes.Vistas.LINE_FORM_BONOS;

        Optional<Customer> customer = customerService.findById(customerId);
        if (customer.isPresent()) {
            try {
                List<Product> products = utilsLineMMAPIService.getProducts(customer.get(), false);
                Optional<Product> selectedProduct = products.stream().filter(p -> product.equalsIgnoreCase(p.getId())).findFirst();
                model.addAttribute(Constantes.Atributos.SELECTED_PRODUCT, selectedProduct.orElse(new Product()));
                model.addAttribute(Constantes.Atributos.LINE, Line.builder().bonos(new ArrayList<>()).build());
            } catch (RuleException e) {
                model.addAttribute(Constantes.Atributos.MESSAGES,
                        Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
            } catch (BusinessException e) {
                LOGGER.error(e.getMessage(), e);
                model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR)
                        .message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
            }
        }
        return view;
    }

    @RequestMapping(value = "share/new/{shareProduct}", method = RequestMethod.GET)
    public String newShareBonus(@PathVariable String shareProduct, Model model) {
        String view = Constantes.Vistas.LINE_FORM_SHARE_BONOS;

        model.addAttribute(Constantes.Atributos.LINE, Line.builder().shareBonus(new Bono()).build());
        model.addAttribute(Constantes.Atributos.BONUS_SHARE_TYPE, TypeShareBonus.NEW.value());
        model.addAttribute(Constantes.Atributos.BONUS_SHARE, lineShareBonusService.findVisible(shareProduct));
        model.addAttribute(Constantes.Atributos.BONUS_SHARE_PROFILE, lineShareBonusService.findAllProfile(shareProduct));
        model.addAttribute(Constantes.Atributos.BONUS_SHARE_PRODUCT, shareProduct);
        return view;
    }

    @RequestMapping(value = "share/use-customer/{customer}/{shareProduct}", method = RequestMethod.GET)
    public String useShareBonusCustomer(@PathVariable String customer, @PathVariable String shareProduct, Model model) {
        String view = Constantes.Vistas.LINE_FORM_SHARE_BONOS;

        try {
            List<Bono> bonosCompartidos = lineShareBonusService.availableUniqueBonusCustomer(Customer.builder().id(customer).build(), shareProduct);
            if (bonosCompartidos != null && !bonosCompartidos.isEmpty()) {
                model.addAttribute(Constantes.Atributos.LINE, Line.builder().shareBonus(bonosCompartidos.get(0)).build());
                model.addAttribute(Constantes.Atributos.BONUS_SHARE_TYPE, TypeShareBonus.USED.value());
                model.addAttribute(Constantes.Atributos.BONUS_SHARE_LINE, bonosCompartidos);
                model.addAttribute(Constantes.Atributos.BONUS_SHARE_PROFILE, lineShareBonusService.findAllProfile(shareProduct));
                model.addAttribute(Constantes.Atributos.BONUS_SHARE_PRODUCT, shareProduct);
            } else {
                newShareBonus(shareProduct, model);
                model.addAttribute(Constantes.Atributos.MESSAGES_SHARE_BONUS, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR)
                        .message(messagesUtils.getMessage(FinalkeyProperties.LINE_NO_BONUS_SHARE)).build()));

            }
        } catch (RuleException e) {
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
            LOGGER.error(e.getMessage(), e);
        } catch (BusinessException e) {
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
            LOGGER.error(e.getMessage(), e);
        }
        return view;
    }

}
