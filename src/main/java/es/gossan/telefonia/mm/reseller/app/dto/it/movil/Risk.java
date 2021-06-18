package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Risk {

    // consumo mensual
    @Getter
    @Setter
    private String margin;

    @Getter
    @Setter
    private Boolean autolock;

    @Getter
    @Setter
    private Boolean autoUnlock;

    // ampliacion mes en curso
    @Getter
    @Setter
    private String increase;

    // cantidad disponible
    @Getter
    @Setter
    private String amount;
}
