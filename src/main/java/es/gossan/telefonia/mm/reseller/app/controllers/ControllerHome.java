package es.gossan.telefonia.mm.reseller.app.controllers;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ControllerHome {

    @RequestMapping("/")
    public String index(HttpServletRequest request) {
        return "home";
    }

    @RequestMapping("/home")
    public String home(HttpServletRequest request) {
        return "home";
    }

}
