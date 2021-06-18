package es.gossan.telefonia.mm.reseller.app.controllers.security;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.documents.security.User;
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthoritiesEnum;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthorityServices;
import es.gossan.telefonia.mm.reseller.app.services.security.DomainService;
import es.gossan.telefonia.mm.reseller.app.services.security.UserService;

@Controller()
@RequestMapping("/user")
public class ControllerUser {

    @Autowired
    private UserService userService;
    @Autowired
    private DomainService domainService;
    @Autowired
    private AuthorityServices authorityServices;
    @Autowired
    private MessagesUtils messagesUtils;

    @RequestMapping("/list")
    public ModelAndView listRecord(Model model) {
        List<User> list = userService.findAll();

        ModelAndView view = new ModelAndView(Constantes.Vistas.USER_LIST);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_USER));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_LIST));
        view.addObject(Constantes.Atributos.LIST, list);
        return view;
    }

    @GetMapping("/record")
    public ModelAndView recordInfo(Model model) {
        return recordInfo(null, model);
    }

    @GetMapping("/record/{id}")
    public ModelAndView recordInfo(@PathVariable String id, Model model) {

        Optional<User> user = null;

        if (!StringUtils.isBlank(id)) {
            user = userService.findById(id);
        } else {
            user = Optional.of(User.builder().domain(Domain.builder().build()).auths(Arrays.asList(AuthoritiesEnum.ACCESO.name())).build());
        }

        ModelAndView view = new ModelAndView(Constantes.Vistas.USER_RECORD);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_USER));
        view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_RECORD));
        view.addObject(Constantes.Atributos.LIST + Constantes.Atributos.DOMAIN, domainService.findAll());
        view.addObject(Constantes.Atributos.PERMISOS, authorityServices.findAll());
        view.addObject(Constantes.Atributos.USER,
                user.orElse(User.builder().domain(Domain.builder().build()).auths(Arrays.asList(AuthoritiesEnum.ACCESO.name())).build()));
        return view;
    }

    @PostMapping("/record")
    public ModelAndView saveRecord(@ModelAttribute User user, Model model) {
        ModelAndView view = null;
        try {
            userService.save(user);
            // view = listRecord(model);
            view = new ModelAndView(Constantes.Redirect.USER_LIST);
        } catch (RuleException e) {
            view = new ModelAndView(Constantes.Vistas.USER_RECORD);
            view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_USER));
            view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + messagesUtils.getMessage(FinalkeyProperties.SCREEN_ACTION_RECORD));
            view.addObject(Constantes.Atributos.LIST + Constantes.Atributos.DOMAIN, domainService.findAll());
            view.addObject(Constantes.Atributos.PERMISOS, authorityServices.findAll());
            view.addObject(Constantes.Atributos.USER, user);
            view.addObject(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(e.getMessage()).build()));
        }
        return view;
    }

    @PostMapping("/delete/{id}")
    public ModelAndView recordDelete(@PathVariable String id, Model model) {
        userService.delete(id);
        return new ModelAndView(Constantes.Redirect.USER_LIST);
    }
}
