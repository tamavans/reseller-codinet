package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.services.LineRoamingService;

@Controller
@RequestMapping("/line/roaming")
public class ControllerLineRoaming {

    private static final Logger LOGGER = LogManager.getLogger(ControllerLineRoaming.class);

    @Autowired
    private LineRoamingService lineRoamingService;

    @Autowired
    private MessagesUtils messagesUtils;

    @Autowired
    private ViewLineHelper viewLineHelper;

    @PostMapping("/enable/{id}")
    public ModelAndView enableRoaming(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineRoamingService.enableRoaming(Line.builder().id(id).build());
            view = new ModelAndView(Constantes.Redirect.LINE_RECORD + id);
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.INFO)
                    .message(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_MARGIN_DO)).build()));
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

    @PostMapping("/disable/{id}")
    public ModelAndView disableRoaming(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineRoamingService.disableRoaming(Line.builder().id(id).build());
            view = new ModelAndView(Constantes.Redirect.LINE_RECORD + id);
            view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.INFO)
                    .message(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_MARGIN_DO)).build()));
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
