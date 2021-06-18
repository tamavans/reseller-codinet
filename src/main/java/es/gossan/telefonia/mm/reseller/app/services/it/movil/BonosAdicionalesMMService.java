package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;

public interface BonosAdicionalesMMService {

    List<Bono> findAll();

    void addBonus(Line line, Bono bono) throws BusinessException;
}
