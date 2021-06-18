package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IccidStatus {

    @Getter
    @Setter
    private String msisdn;
    @Getter
    @Setter
    private String date;
    @Getter
    @Setter
    private String hour;
    @Getter
    @Setter
    private String changeReason;
    @Getter
    @Setter
    private String iccid;
    @Getter
    @Setter
    private String iccidReplacement;
    @Getter
    @Setter
    private String status;
    @Getter
    @Setter
    private String description;
    @Getter
    @Setter
    private Customer customer;
}
