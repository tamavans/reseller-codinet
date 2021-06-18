package es.gossan.telefonia.mm.reseller.app.services;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidReason;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.IccidStatus;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;

@Service
public class LineSIMServiceImpl implements LineSIMService {

    @Autowired
    private LineService lineService;

    @Autowired
    private LineMMAPIService lineMMAPIService;

    @Autowired
    private MessagesUtils messagesUtils;

    private Line setupChangeSIM(Line line) throws RuleException, BusinessException {
        Line entity = lineService.findById(line.getId()).orElseThrow(() -> new RuleException(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
        entity.setStatusLine(StatusLine.CHANGE_ICCID);
        entity.setIccid(line.getIccid());
        return entity;
    }

    private void validarSIMReplace(Line line, IccidReason reason) throws RuleException {
        if (StringUtils.isBlank(line.getIccid())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_SIM_REPLACE_ICCID_NEW_REQUIRED));
        }
        if (StringUtils.isBlank(line.getMsisdns())) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_SIM_REPLACE_MSISDN_REQUIRED));
        }
        if (reason == null) {
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.LINE_SIM_REPLACE_REASON_REQUIRED));
        }
    }

    @Override
    public void changeSIM(Line line, IccidReason reason) throws BusinessException, RuleException {
        validarSIMReplace(line, reason);
        Line entity = setupChangeSIM(line);
        lineMMAPIService.changeSim(line, reason);
        lineService.save(entity);
    }

    @Override
    public IccidStatus checkStatusChangeSIM(Line line) throws BusinessException, RuleException {
        Line entity = lineService.findById(line.getId())
                .orElseThrow(() -> new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND)));
        IccidStatus status = lineMMAPIService.statusChangeSim(entity);
        status.setCustomer(entity.getCustomer());
        if (Constantes.MasMovilStatusLine.CHANGE_ICCID_ACCEPTED.equalsIgnoreCase(status.getStatus())) {
            entity.setStatusLine(StatusLine.ACTIVE);
            lineService.save(entity);
        } else {
            if (Constantes.MasMovilStatusLine.CHANGE_ICCID_REJECTED.equalsIgnoreCase(status.getStatus())) {
                entity.setStatusLine(StatusLine.BLOCK);
                entity.setIccid(status.getIccid());
                lineService.save(entity);
            }
        }
        return status;
    }
}
