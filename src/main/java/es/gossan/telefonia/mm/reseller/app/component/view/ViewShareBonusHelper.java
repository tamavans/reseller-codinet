package es.gossan.telefonia.mm.reseller.app.component.view;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.TypeShareBonus;
import es.gossan.telefonia.mm.reseller.app.services.LineShareBonusService;

@Component("viewShareBonusHelper")
public class ViewShareBonusHelper {

    private static final Logger LOGGER = LogManager.getLogger(ViewShareBonusHelper.class);

    @Autowired
    private LineShareBonusService lineShareBonusService;

    public void addListSelectNew(ModelAndView view, String shareProduct) {
        view.addObject(Constantes.Atributos.BONUS_SHARE_TYPE, TypeShareBonus.NEW.value());
        view.addObject(Constantes.Atributos.BONUS_SHARE, lineShareBonusService.findAll(shareProduct));
        view.addObject(Constantes.Atributos.BONUS_SHARE_PROFILE, lineShareBonusService.findAllProfile(shareProduct));
        view.addObject(Constantes.Atributos.BONUS_SHARE_PRODUCT, shareProduct);
    }

    public void addListSelectUsed(ModelAndView view, Customer customer, String shareProduct) {
        view.addObject(Constantes.Atributos.BONUS_SHARE_TYPE, TypeShareBonus.USED.value());
        try {
            view.addObject(Constantes.Atributos.BONUS_SHARE_LINE, lineShareBonusService.availableUniqueBonusCustomer(customer, shareProduct));
        } catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
        }

        view.addObject(Constantes.Atributos.BONUS_SHARE_PROFILE, lineShareBonusService.findAllProfile(shareProduct));
        view.addObject(Constantes.Atributos.BONUS_SHARE_PRODUCT, shareProduct);
    }

    public void addListSelectUsedLine(ModelAndView view, Line line, String shareProduct) {
        view.addObject(Constantes.Atributos.BONUS_SHARE_TYPE, TypeShareBonus.USED.value());
        try {

            List<Bono> bonosDisponibles = lineShareBonusService.availableUniqueBonusCustomer(line.getCustomer(), shareProduct);

            if (line.getShareBonus() != null && !StringUtils.isBlank(line.getShareBonus().getIdBonusShare())) {

                if (bonosDisponibles == null || bonosDisponibles.isEmpty()) {
                    bonosDisponibles = Arrays.asList(line.getShareBonus());
                } else {
                    if (bonosDisponibles.stream().filter(bono -> bono.getIdBonusShare().equals(line.getShareBonus().getIdBonusShare()))
                            .count() == 0) {
                        bonosDisponibles.add(line.getShareBonus());
                    }
                }

            }
            view.addObject(Constantes.Atributos.BONUS_SHARE_LINE, bonosDisponibles);
        } catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
        }

        view.addObject(Constantes.Atributos.BONUS_SHARE_PROFILE, lineShareBonusService.findAllProfile(shareProduct));
        view.addObject(Constantes.Atributos.BONUS_SHARE_PRODUCT, shareProduct);
    }
}
