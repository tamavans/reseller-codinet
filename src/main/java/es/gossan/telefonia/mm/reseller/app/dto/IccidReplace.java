package es.gossan.telefonia.mm.reseller.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class IccidReplace {

    @Getter
    @Setter
    private String id;
    @Getter
    @Setter
    private String msisdns;
    @Getter
    @Setter
    private String iccid;
    @Getter
    @Setter
    private String iccidNew;
    @Getter
    @Setter
    private String reason;
}
