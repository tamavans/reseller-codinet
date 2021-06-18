package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsultaConsumo {

    @Getter
    @Setter
    private List<ApunteConsumo> voiceMobile;
    @Getter
    @Setter
    private List<ApunteConsumo> voiceNational;
    @Getter
    @Setter
    private List<ApunteConsumo> voiceInternational;
    @Getter
    @Setter
    private List<ApunteConsumo> intelligentNetwork;
    @Getter
    @Setter
    private List<ApunteConsumo> data;
}
