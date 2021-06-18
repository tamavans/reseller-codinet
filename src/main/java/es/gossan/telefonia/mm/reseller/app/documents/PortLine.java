package es.gossan.telefonia.mm.reseller.app.documents;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
public class PortLine extends Line {

    @Getter
    @Setter
    private String fromIccid;

    @Getter
    @Setter
    private String fromServiceProvider;

    @Getter
    @Setter
    private SimCardType simCardType;

    @Getter
    @Setter
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date requestDate;

    @Getter
    @Setter
    private Date portingDate;

    @Getter
    @Setter
    private Date finalDate;

    @Getter
    @Setter
    private Boolean customerIsTitular;

    @Getter
    @Setter
    private Customer titular;

    @Getter
    @Setter
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fromDate;

    @Getter
    @Setter
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date toDate;

    @Getter
    @Setter
    private StatusMasMovil statusMasMovil;
}
