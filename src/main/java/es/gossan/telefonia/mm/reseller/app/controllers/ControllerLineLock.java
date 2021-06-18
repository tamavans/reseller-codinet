package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.ArrayList;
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
import es.gossan.telefonia.mm.reseller.app.services.LineLockService;

@Controller
@RequestMapping("/line/block")
public class ControllerLineLock {

    private static final Logger LOGGER = LogManager.getLogger(ControllerLineLock.class);

    @Autowired
    private LineLockService lineLockService;
    @Autowired
    private ViewLineHelper viewLineHelper;
    @Autowired
    private MessagesUtils messagesUtils;

    @PostMapping("/fraude/{id}")
    public ModelAndView fraude(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineLockService.fraudLock(Line.builder().id(id).build());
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

    @PostMapping("/hurto/{id}")
    public ModelAndView hurto(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineLockService.theftLock(Line.builder().id(id).build());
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

    @PostMapping("/restric/{id}")
    public ModelAndView callBaringLock(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineLockService.callBaringLock(Line.builder().id(id).build());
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

    @PostMapping("/desvio/{id}")
    public ModelAndView hotLineLock(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineLockService.hotLineLock(Line.builder().id(id).build());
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

    @PostMapping("/unlock/{id}")
    public ModelAndView unlock(@PathVariable String id, Model model) {
        ModelAndView view = null;
        List<MessageDTO> messageList = new ArrayList<>();
        try {
            lineLockService.unLock(Line.builder().id(id).build());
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
