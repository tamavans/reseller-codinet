package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

import es.gossan.telefonia.mm.reseller.app.documents.Line;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Promocion {

    @Getter
    @Setter
    private String id;

    @Getter
    @Setter
    private Line line;

}
