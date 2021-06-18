package es.gossan.telefonia.mm.reseller.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FiltroConsultaConsumo {
    @Getter
    @Setter
    private Integer month;
    @Getter
    @Setter
    private Integer year;
    @Getter
    @Setter
    private String lineId;
}
