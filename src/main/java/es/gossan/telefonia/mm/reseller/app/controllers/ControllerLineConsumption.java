package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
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
import es.gossan.telefonia.mm.reseller.app.dto.ConsumptionDTO;
import es.gossan.telefonia.mm.reseller.app.dto.FiltroConsultaConsumo;
import es.gossan.telefonia.mm.reseller.app.dto.Item;
import es.gossan.telefonia.mm.reseller.app.services.LineConsumptionService;
import es.gossan.telefonia.mm.reseller.app.services.LineService;

@Controller
@RequestMapping("/line")
public class ControllerLineConsumption {

    private static final Logger LOGGER = LogManager.getLogger(ControllerLineConsumption.class);

    @Autowired
    private LineService lineService;
    @Autowired
    private LineConsumptionService lineConsumptionService;
    @Autowired
    private MessagesUtils messagesUtils;

    @GetMapping("/consumption/{id}")
    public ModelAndView prepared(@PathVariable String id) {
        GregorianCalendar now = new GregorianCalendar();
        Optional<Line> line = Optional.empty();
        try {
            line = lineService.findById(id);
        } catch (RuleException e) {
            LOGGER.error(e.getMessage(), e);
        } catch (BusinessException e) {
            LOGGER.error(e.getMessage(), e);
        }
        return prepareConsumptionView(line.get(),
                FiltroConsultaConsumo.builder().month(now.get(GregorianCalendar.MONTH)).year(now.get(GregorianCalendar.YEAR)).build(),

                ConsumptionDTO.builder().data(Collections.emptyList()).voice(Collections.emptyList()).build());
    }

    @PostMapping("/consumption/{id}")
    public ModelAndView create(@PathVariable String id, @ModelAttribute FiltroConsultaConsumo filtro, Model model) {
        Optional<Line> line = Optional.empty();
        ConsumptionDTO consumo = null;
        try {
            line = lineService.findById(id);
            if (line.isPresent()) {
                GregorianCalendar gc = new GregorianCalendar();
                gc.set(GregorianCalendar.DAY_OF_MONTH, 1);
                gc.set(GregorianCalendar.MONTH, filtro.getMonth());
                gc.set(GregorianCalendar.YEAR, filtro.getYear());
                consumo = lineConsumptionService.consumption(
                        Line.builder().msisdns(line.get().getMsisdns()).createDate(gc.getTime()).customer(line.get().getCustomer()).build());
            }
        } catch (RuleException e) {
            LOGGER.error(e.getMessage(), e);
        } catch (BusinessException e) {
            LOGGER.error(e.getMessage(), e);
        }
        return prepareConsumptionView(line.get(), filtro, consumo);
    }

    private ModelAndView prepareConsumptionView(Line line, FiltroConsultaConsumo filtro, ConsumptionDTO consumo) {
        ModelAndView view = null;
        view = new ModelAndView(Constantes.Vistas.LINE_CONSUMPTION);
        view.addObject(Constantes.Atributos.PAGE_TITLE, messagesUtils.getMessage(FinalkeyProperties.SCREEN_TITLE_CONSUMPTION_LINE));
        if (line != null && !StringUtils.isEmpty(line.getMsisdns()))
            view.addObject(Constantes.Atributos.SMALL_TITLE, " | " + line.getMsisdns());

        view.addObject(Constantes.Atributos.LINE, line);
        view.addObject(Constantes.Atributos.YEARS, years());
        view.addObject(Constantes.Atributos.MONTHS, months());
        view.addObject(Constantes.Atributos.FILTER_CONSUMPTION, filtro);
        view.addObject(Constantes.Atributos.CONSUMPTION, consumo);
        return view;
    }

    private List<Item> years() {
        GregorianCalendar fecha = new GregorianCalendar();
        int actualYear = fecha.get(GregorianCalendar.YEAR);
        fecha.add(GregorianCalendar.MONTH, -Constantes.MasMovilLimits.CONSUMPTION_MONTH);
        List<Item> yearsAviable = new ArrayList<Item>();
        for (int yearCounter = fecha.get(GregorianCalendar.YEAR); yearCounter <= actualYear; yearCounter++)
            yearsAviable.add(Item.builder().id(String.valueOf(yearCounter)).name(String.valueOf(yearCounter)).build());
        return yearsAviable;
    }

    private List<Item> months() {

        GregorianCalendar fecha = new GregorianCalendar();
        fecha.add(GregorianCalendar.MONTH, -Constantes.MasMovilLimits.CONSUMPTION_MONTH);
        List<Item> monthsAviable = new ArrayList<Item>();
        for (int monthCounter = fecha.get(GregorianCalendar.MONTH), max = fecha.get(GregorianCalendar.MONTH)
                + Constantes.MasMovilLimits.CONSUMPTION_MONTH; monthCounter <= max; monthCounter++) {
            monthsAviable.add(Item.builder().id(String.valueOf(monthCounter % GregorianCalendar.UNDECIMBER))
                    .name(messagesUtils.getMessage(
                            new StringBuilder(FinalkeyProperties.MONTH_LABEL).append(monthCounter % GregorianCalendar.UNDECIMBER).toString()))
                    .build());
        }
        return monthsAviable;

        /*
         * return Arrays.asList(Item.builder().id(String.valueOf(Calendar.JANUARY)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.JANUARY).toString())).build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.FEBRUARY)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.FEBRUARY).toString())) .build(),
         * Item.builder().id(String.valueOf(Calendar.MARCH)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.MARCH).toString())).build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.APRIL)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.APRIL).toString())).build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.MAY)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.MAY).toString())).build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.JUNE)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.JUNE).toString())).build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.JULY)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.JULY).toString())).build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.AUGUST)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.AUGUST).toString())).build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.SEPTEMBER)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.SEPTEMBER).toString())) .build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.OCTOBER)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.OCTOBER).toString())) .build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.NOVEMBER)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.NOVEMBER).toString())) .build(),
         * 
         * Item.builder().id(String.valueOf(Calendar.DECEMBER)) .name(messagesUtils.getMessage(new
         * StringBuilder(FinalkeyProperties.MONTH_LABEL).append(Calendar.DECEMBER).toString())) .build());
         */
    }

}
