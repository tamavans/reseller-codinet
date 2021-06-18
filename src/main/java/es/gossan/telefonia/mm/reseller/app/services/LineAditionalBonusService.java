package es.gossan.telefonia.mm.reseller.app.services;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;

public interface LineAditionalBonusService {

    List<Bono> findAllBonus();

    void addBonus(Line line, Bono bono) throws BusinessException;
}
