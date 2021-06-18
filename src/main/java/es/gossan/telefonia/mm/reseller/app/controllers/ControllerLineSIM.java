package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.IccidReplace;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidReason;
import es.gossan.telefonia.mm.reseller.app.services.LineSIMService;
import es.gossan.telefonia.mm.reseller.app.services.LineService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.ICCIDChangeReason;

@Controller
@RequestMapping("/line/iccid")
public class ControllerLineSIM {

    private static final Logger LOGGER = LogManager.getLogger(ControllerLine.class);

    @Autowired
    private LineService lineService;
    @Autowired
    private LineSIMService lineSIMService;
    @Autowired
    private ICCIDChangeReason iccidChangeReason;
    @Autowired
    private MessagesUtils messagesUtils;

    @GetMapping("/change/{id}")
    public ModelAndView viewChangeICCID(@PathVariable String id, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.LINE_CHANGE_ICCID);

        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_REPLACE_SIM));
        try {
            view.addObject(Constantes.Atributos.LINE, lineService.findById(id)
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND))));
            view.addObject(Constantes.Atributos.REASONS, iccidChangeReason.reasons());
        } catch (RuleException re) {
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(ex.getMessage()).build()));
        }
        return view;
    }

    @PostMapping("/change/{id}")
    public ModelAndView changeICCID(@PathVariable String id, @ModelAttribute IccidReplace dto, Model model) {
        ModelAndView view = null;
        try {
            dto.setId(id);
            Line line = lineService.findById(id)
                    .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND)));
            lineSIMService.changeSIM(Line.builder().id(id).msisdns(line.getMsisdns()).iccid(dto.getIccidNew()).build(),
                    IccidReason.valueOf(dto.getReason()));
            // view = new ModelAndView(Constantes.Redirect.CUSTOMER_INFO + String.valueOf(line.getCustomer().getId()));
            view = new ModelAndView(Constantes.Redirect.ICCID_STATUS_CHANGE + String.valueOf(line.getId()));
        } catch (RuleException re) {
            view = viewChangeICCID(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            view = viewChangeICCID(dto.getId(), model);
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }
        return view;
    }

    @GetMapping("/status/change/{id}")
    public ModelAndView statusChangeICCID(@PathVariable String id, Model model) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.LINE_STATUS_CHANGE_ICCID);

        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_LINE));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_REPLACE_SIM));
        try {
            view.addObject(Constantes.Atributos.LINE, lineSIMService.checkStatusChangeSIM(Line.builder().id(id).build()));
        } catch (RuleException re) {
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            LOGGER.error(ex.getMessage(), ex);
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(ex.getMessage()).build()));
        }
        return view;
    }
}
