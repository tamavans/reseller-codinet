package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.dto.Item;

@Service
public class ICCIDChangeReasonImpl implements ICCIDChangeReason {

    @Override
    public List<Item> reasons() {
        return Arrays.asList(Item.builder().id("PER").name("Perdida Tarjeta").build(),

                Item.builder().id("ROT").name("Rotura o Deterioro").build(),

                Item.builder().id("ROB").name("Robo").build(),

                Item.builder().id("R4G").name("Reemplazo a SIM 4G").build(),

                Item.builder().id("OTH").name("Otros Motivos").build());
    }

}
