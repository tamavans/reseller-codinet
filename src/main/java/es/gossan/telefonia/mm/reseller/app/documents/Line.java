package es.gossan.telefonia.mm.reseller.app.documents;

import java.util.Date;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;

import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.StatusLineAction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Line {

    @Id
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
    private String product;
    @Getter
    @Setter
    private List<Bono> bonos;
    @Getter
    @Setter
    private Bono shareBonus;
    @Getter
    @Setter
    private ObjectId customerId;
    @Transient
    @Getter
    @Setter
    private Customer customer;
    @Getter
    @Setter
    private StatusLine statusLine;
    @Getter
    @Setter
    private String contract;
    @Getter
    @Setter
    private Date createDate;
    @Getter
    @Setter
    private Date updateDate;
    @Getter
    @Setter
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date changeProductDate;
    @Getter
    @Setter
    private Boolean roamingActive;
    @Getter
    @Setter
    private Integer motive;
    @Getter
    @Setter
    private StatusLineAction statusDetail;
}
