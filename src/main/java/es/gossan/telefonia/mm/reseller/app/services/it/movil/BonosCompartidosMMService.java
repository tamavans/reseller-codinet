package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.dto.Item;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;

public interface BonosCompartidosMMService {

    List<Bono> findAll(String shareProductId);

    List<Item> findAllProfile(String shareProductId);

    List<Bono> findVisible(String shareProductId);
}
