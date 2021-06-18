package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.services.LineAditionalBonusService;
import es.gossan.telefonia.mm.reseller.app.services.LineService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;

@Controller
@RequestMapping("/line/bonus")
public class ControllerLineAditionalBonus {

    private static final Logger LOGGER = LogManager.getLogger(ControllerLineAditionalBonus.class);
    @Autowired
    private LineMMAPIService lineMMAPIService;
    @Autowired
    private LineService lineService;
    @Autowired
    private LineAditionalBonusService lineAditionalBonusService;

    @Autowired
    private MessagesUtils messagesUtils;

    @GetMapping("/additional/{id}")
    public ModelAndView additionalBonus(@PathVariable String id, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.ADDITIONAL_BONUS_LINE);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE_ADDITIONAL_BONUS));
        try {
            Optional<Line> line = lineService.findById(id);
            if (line.isPresent()) {
                view.addObject(Constantes.Atributos.SMALL_TITLE,
                        " | " + ((StringUtils.isBlank(line.get().getMsisdns()) ? messagesUtils.getMessage(FinalkeyProperties.LINE_NEW_WAIT_PHONE)
                                : line.get().getMsisdns())));
                view.addObject(Constantes.Atributos.CUSTOMER, line.get().getCustomer());
                List<MasMovilLine> masMovilLine = lineMMAPIService.findLineDTO(line.get());
                if (masMovilLine != null && !masMovilLine.isEmpty()) {
                    MasMovilLine mline = masMovilLine.get(0);
                    mline.setId(line.get().getId());
                    view.addObject(Constantes.Atributos.LINE, mline);
                }
                view.addObject(Constantes.Atributos.BONOS, lineAditionalBonusService.findAllBonus());
            }
        } catch (RuleException re) {
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }

    @PostMapping("/additional/{id}/{bonus}")
    public ModelAndView addBonus(@PathVariable String id, @PathVariable String bonus, Model model) {
        ModelAndView view = null;

        try {
            lineAditionalBonusService.addBonus(Line.builder().id(id).build(), Bono.builder().id(bonus).build());
            view = additionalBonus(id, model);
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.INFO).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_SUCESS)).build()));
        } catch (RuleException re) {
            view = additionalBonus(id, model);
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            view = additionalBonus(id, model);
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }

        return view;
    }
}
