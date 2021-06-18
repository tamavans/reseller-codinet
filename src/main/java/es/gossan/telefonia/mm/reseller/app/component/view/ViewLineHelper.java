package es.gossan.telefonia.mm.reseller.app.component.view;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.services.LineService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@Component("viewLineHelper")
public class ViewLineHelper {

    @Autowired
    private LineService lineService;

    @Autowired
    private MessagesUtils messagesUtils;

    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;

    public ModelAndView recordInfo(String id, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.RECORD_LINE);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE));
        try {
            Optional<Line> line = lineService.findById(id);
            if (line.isPresent()) {
                view.addObject(Constantes.Atributos.SMALL_TITLE,
                        " | " + ((StringUtils.isBlank(line.get().getMsisdns()) ? messagesUtils.getMessage(FinalkeyProperties.LINE_NEW_WAIT_PHONE)
                                : line.get().getMsisdns())));
                view.addObject(Constantes.Atributos.LINE, line.get());
                List<Product> tarifas = utilsLineMMAPIService.getProducts(line.get().getCustomer(), false);
                view.addObject(Constantes.Atributos.PRODUCTS, tarifas);
                view.addObject(Constantes.Atributos.SELECTED_PRODUCT, new Product());
                if (tarifas != null && !tarifas.isEmpty()) {
                    for (Product p : tarifas) {
                        if (p.getId().equals(line.get().getProduct())) {
                            view.addObject(Constantes.Atributos.SELECTED_PRODUCT, p);
                            break;
                        }
                    }
                }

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

}
