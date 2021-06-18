package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApunteConsumo {

    @Getter
    @Setter
    private String callingNumber;
    @Getter
    @Setter
    private String calledNumber;
    @Getter
    @Setter
    private String destinationDetails;
    @Getter
    @Setter
    private String date;
    @Getter
    @Setter
    private String hour;
    @Getter
    @Setter
    private String chartTimeSec;
    @Getter
    @Setter
    private Double price;
    @Getter
    @Setter
    private Double tariffPrice;
    @Getter
    @Setter
    private Double dataDownLink;
    @Getter
    @Setter
    private Double dataUpLink;

}
