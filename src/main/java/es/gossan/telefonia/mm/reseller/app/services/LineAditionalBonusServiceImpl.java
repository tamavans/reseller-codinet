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
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.BonosAdicionalesMMService;

@Service
public class LineAditionalBonusServiceImpl implements LineAditionalBonusService {

    @Autowired
    private LineService lineService;
    @Autowired
    private BonosAdicionalesMMService bonosAdicionalesMMService;

    @Autowired
    private MessagesUtils messagesUtils;

    private void validateAddBonus(Line line, Bono bono) {
        if (line == null || StringUtils.isBlank(line.getId()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.ADDITIONAL_BONUS_RULE_LINE_EMPTY));

        if (bono == null || StringUtils.isBlank(bono.getId()))
            throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.ADDITIONAL_BONUS_RULE_BONUS_EMPTY));
    }

    @Override
    public List<Bono> findAllBonus() {
        return bonosAdicionalesMMService.findAll();
    }

    @Override
    public void addBonus(Line line, Bono bono) throws BusinessException {
        validateAddBonus(line, bono);

        Optional<Line> entity = lineService.findById(line.getId());
        if (entity.isPresent()) {
            bonosAdicionalesMMService.addBonus(entity.get(), bono);
        }
    }
}
