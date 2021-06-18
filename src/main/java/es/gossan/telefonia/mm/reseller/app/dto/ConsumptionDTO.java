package es.gossan.telefonia.mm.reseller.app.dto;

import java.util.Collection;

import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ApunteConsumo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsumptionDTO {

    @Getter
    private SummaryDataConsumptionDTO summaryData;
    @Getter
    private SummaryCallConsumptionDTO summaryVoice;
    @Getter
    private Collection<ApunteConsumo> voice;
    @Getter
    private Collection<ApunteConsumo> data;

}
