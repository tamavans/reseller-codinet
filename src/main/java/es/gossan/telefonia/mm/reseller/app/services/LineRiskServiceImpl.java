package es.gossan.telefonia.mm.reseller.app.services;

import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Risk;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.RiskAction;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;

@Service
public class LineRiskServiceImpl implements LineRiskService {

    @Autowired
    private LineService lineService;
    @Autowired
    private LineMMAPIService lineMMAPIService;
    @Autowired
    private MessagesUtils messagesUtils;

    public Risk getRiskLine(Line line) throws BusinessException, RuleException {
        List<Risk> riskList = lineMMAPIService.queryRisk(line);
        if (riskList != null && !riskList.isEmpty()) {
            return riskList.get(0);
        }
        return null;
    }

    private void validateUpdateMargin(Line line, Risk risk) {
        if (line == null || StringUtils.isBlank(line.getId()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));

        if (risk == null || StringUtils.isBlank(risk.getMargin()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_MARGIN_VALID_REQUIRED));

        risk.setMargin(StringUtils.replace(risk.getMargin(), ",", "."));

        try {
            if (Double.parseDouble(risk.getMargin()) <= 0) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_MARGIN_VALID_POSTIVE));
            }
        } catch (NumberFormatException nfe) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_MARGIN_VALID_POSTIVE));
        }
    }

    @Override
    public void updateRiskLineMargin(Line line, Risk risk) throws BusinessException, RuleException {
        validateUpdateMargin(line, risk);

        Optional<Line> entity = lineService.findById(line.getId());
        if (entity.isPresent()) {
            lineMMAPIService.changeRisk(entity.get(), RiskAction.CAMBIO_RIESGO_MENSUAL, risk.getMargin());
        } else {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        }
    }

    private void validateUpdateIncrease(Line line, Risk risk) {
        if (line == null || StringUtils.isBlank(line.getId()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));

        if (risk == null || StringUtils.isBlank(risk.getIncrease()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_INCREASE_VALID_REQUIRED));

        risk.setIncrease(StringUtils.replace(risk.getIncrease(), ",", "."));

        try {
            if (Double.parseDouble(risk.getIncrease()) <= 0) {
                throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_INCREASE_VALID_POSTIVE));
            }
        } catch (NumberFormatException nfe) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_RISK_CHANGE_MONTH_INCREASE_VALID_POSTIVE));
        }
    }

    @Override
    public void updateRiskLineIncrease(Line line, Risk risk) throws BusinessException, RuleException {
        validateUpdateIncrease(line, risk);
        Optional<Line> entity = lineService.findById(line.getId());
        if (entity.isPresent()) {
            lineMMAPIService.changeRisk(entity.get(), RiskAction.AMPLIACION_RIESGO_MES_EN_CURSO, risk.getIncrease());
        } else {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        }
    }

    private void validateUpdateFlags(Line line, Risk risk) {
        if (line == null || StringUtils.isBlank(line.getId()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));

        if (risk == null)
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCES_NOT_DATA));
    }

    @Override
    public void updateRiskLineFlags(Line line, Risk risk) throws BusinessException, RuleException {
        validateUpdateFlags(line, risk);

        Optional<Line> entity = lineService.findById(line.getId());
        if (entity.isPresent()) {
            // En ambos casos el api nos obliga a enviar una cantidad aunque no sea lo que estemos modificando, le ponemos 5 que es el minimo
            // permitido.
            lineMMAPIService.changeRisk(entity.get(), Boolean.TRUE.equals(risk.getAutolock()) ? RiskAction.BLOQUEO_LINEA_SUPERA_R_MENSUAL
                    : RiskAction.NO_BLOQUEO_LINEA_SUPERA_R_MENSUAL, "5");
            lineMMAPIService.changeRisk(entity.get(),
                    Boolean.TRUE.equals(risk.getAutolock()) ? RiskAction.DESBLOQUEO_AUTO_DIA_UNO : RiskAction.NO_DESBLOQUEO_AUTO_DIA_UNO, "5");
        } else {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        }
    }

}
