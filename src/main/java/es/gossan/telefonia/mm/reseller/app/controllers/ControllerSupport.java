package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.validation.constraints.NotEmpty;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.SupportDTO;
import es.gossan.telefonia.mm.reseller.app.services.MailService;

@Controller
@RequestMapping("/support")
public class ControllerSupport {

    @NotEmpty
    @Value("${app.reseller.support.email}")
    private String mailsupport;
    @Value("${app.reseller.support.cc.email}")
    private String ccMail;
    @Value("${app.reseller.it.mm.movil.reseller_id}")
    private String resellerId;
    @NotEmpty
    @Value("${app.reseller.support.template}")
    private String supportTemplate;

    @Autowired
    private MessagesUtils messagesUtils;

    @Autowired
    private MailService mailService;

    @GetMapping("/")
    public ModelAndView formSearch(Model model) {

        ModelAndView view = new ModelAndView(Constantes.Vistas.SUPPORT);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_SUPPORT));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_ALTA));
        return view;
    }

    @PostMapping("/")
    public ModelAndView searchRecord(@ModelAttribute SupportDTO support) {
        ModelAndView view = new ModelAndView(Constantes.Vistas.SUPPORT);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_SUPPORT));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_ALTA));
        Map<String, Object> map = new HashMap<>();
        map.put("dto", support);
        map.put("resellerId", resellerId);
        if (!StringUtils.isBlank(support.getEmail()))
            map.put(MailService.KEY_REPLY_TO, support.getEmail());

        if (!StringUtils.isBlank(ccMail)) {
            map.put(MailService.KEY_CC_MAIL, ccMail);
        }
        mailService.sendMessage(supportTemplate, mailsupport, String.format("%s [Incidencia][Movil][%s]", resellerId, support.getMotivoServicio()),
                map);

        view.addObject(Constantes.Atributos.MESSAGES, Arrays.asList(
                MessageDTO.builder().type(MessageDTO.Type.INFO).message(messagesUtils.getMessage(FinalkeyProperties.SUPPORT_SENDED)).build()));
        return view;
    }

}
