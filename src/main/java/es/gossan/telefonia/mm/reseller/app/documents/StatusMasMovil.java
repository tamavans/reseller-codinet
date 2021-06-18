package es.gossan.telefonia.mm.reseller.app.documents;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StatusMasMovil {

    @Getter
    @Setter
    private String phase;
    @Getter
    @Setter
    private String phaseId;
    @Getter
    @Setter
    private String subState;
    @Getter
    @Setter
    private String subStateId;
}
