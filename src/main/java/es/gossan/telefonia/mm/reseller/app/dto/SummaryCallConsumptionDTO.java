package es.gossan.telefonia.mm.reseller.app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class SummaryCallConsumptionDTO {

    @Getter
    private Long totalCall;
    @Getter
    private Long duration;

    public void incTotalConnection() {
        totalCall++;
    }

    public void addDuration(long duration) {
        this.duration += duration;
    }
}
