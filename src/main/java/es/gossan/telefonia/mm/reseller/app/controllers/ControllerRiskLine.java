package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.Arrays;
import java.util.Optional;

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
import es.gossan.telefonia.mm.reseller.app.dto.MessageDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Risk;
import es.gossan.telefonia.mm.reseller.app.services.LineRiskService;
import es.gossan.telefonia.mm.reseller.app.services.LineService;

@Controller
@RequestMapping("/line/risk")
public class ControllerRiskLine {

    @Autowired
    private LineRiskService lineRiskService;
    @Autowired
    private LineService lineService;
    @Autowired
    private MessagesUtils messagesUtils;

    @GetMapping("/{id}")
    public ModelAndView prepared(@PathVariable String id, Model model) {

        ModelAndView view = new ModelAndView(Constantes.Vistas.RISK_LINE);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_RISK));
        try {
            Optional<Line> line = lineService.findById(id);
            if (line != null && line.isPresent()) {
                view.addObject(Constantes.Atributos.LINE, line.get());
                Risk risk = lineRiskService.getRiskLine(line.get());
                view.addObject(Constantes.Atributos.RISK, risk);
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

    @PostMapping("/{id}")
    public ModelAndView updateFlags(@PathVariable String id, @ModelAttribute Risk risk, Model model) {
        ModelAndView view = null;
        try {
            lineRiskService.updateRiskLineFlags(Line.builder().id(id).build(), risk);
            view = new ModelAndView(Constantes.Redirect.LINE_RECORD + id);
        } catch (RuleException re) {
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }

        return view;
    }

    @PostMapping("/{id}/margin")
    public ModelAndView updateMonthMargin(@PathVariable String id, @ModelAttribute Risk risk, Model model) {
        ModelAndView view = null;

        try {
            lineRiskService.updateRiskLineMargin(Line.builder().id(id).build(), risk);
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.INFO)
                    .message(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_MARGIN_DO)).build()));
            // Optional<Line> line = lineService.findById(id);
            // view = new ModelAndView(Constantes.Redirect.CUSTOMER_INFO + line.get().getCustomer().getId());
        } catch (RuleException re) {
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }

        return view;
    }

    @PostMapping("/{id}/increase")
    public ModelAndView updateMonthIncrease(@PathVariable String id, @ModelAttribute Risk risk, Model model) {
        ModelAndView view = null;

        try {
            lineRiskService.updateRiskLineIncrease(Line.builder().id(id).build(), risk);
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.INFO)
                    .message(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_EXTEND_DO)).build()));
            // Optional<Line> line = lineService.findById(id);
            // view = new ModelAndView(Constantes.Redirect.CUSTOMER_INFO + line.get().getCustomer().getId());
        } catch (RuleException re) {
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES,
                    Arrays.asList(MessageDTO.builder().type(MessageDTO.Type.ERROR).message(re.getMessage()).build()));
        } catch (BusinessException ex) {
            view = prepared(id, model);
            model.addAttribute(Constantes.Atributos.MESSAGES, Arrays.asList(
                    MessageDTO.builder().type(MessageDTO.Type.ERROR).message(messagesUtils.getMessage(FinalkeyProperties.GENERIC_ERROR)).build()));
        }

        return view;
    }

}
