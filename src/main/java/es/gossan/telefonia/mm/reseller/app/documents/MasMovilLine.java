package es.gossan.telefonia.mm.reseller.app.documents;

import java.util.List;

import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import lombok.Getter;
import lombok.Setter;

public class MasMovilLine extends Line {

    @Getter
    @Setter
    private String status;
    @Getter
    @Setter
    private String statusDescription;
    @Getter
    @Setter
    private String puk;
    @Getter
    @Setter
    private String activateDate;
    @Getter
    @Setter
    private String statusDate;
    @Getter
    @Setter
    private String typeIccid;
    @Getter
    @Setter
    private List<Bono> addtionalBonos;
}
