package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.Map;

import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;

public interface BonosMMService {

    Map<String, Bono> findAll();
}
