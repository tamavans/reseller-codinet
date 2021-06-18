package es.gossan.telefonia.mm.reseller.app.services;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ApunteConsumo;

enum LineConsumptionComparatorImpl implements Comparator<ApunteConsumo> {
    highToLow;

    private static final Logger LOGGER = LogManager.getLogger(LineConsumptionComparatorImpl.class);
    private static final SimpleDateFormat parseDate = new SimpleDateFormat(Constantes.DateFormat.MM_DATE + " " + Constantes.DateFormat.MM_TIME);

    @Override
    public int compare(ApunteConsumo o1, ApunteConsumo o2) {
        try {
            Date dateConsumption1 = parseDate.parse(new StringBuilder(StringUtils.trim(o1.getDate())).append(" ").append(o1.getHour()).toString());
            Date dateConsumption2 = parseDate.parse(new StringBuilder(StringUtils.trim(o2.getDate())).append(" ").append(o2.getHour()).toString());
            return dateConsumption2.compareTo(dateConsumption1);
        } catch (ParseException pe) {
            LOGGER.error(pe.getMessage(), pe);
            return 0;
        }
    }

}
