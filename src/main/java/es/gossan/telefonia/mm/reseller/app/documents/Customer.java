package es.gossan.telefonia.mm.reseller.app.documents;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @Getter
    @Setter
    private String id;

    @Getter
    @Setter
    private String refClienteMasMovil;

    @Getter
    @Setter
    private TipoDocumentoFiscal tipoDocumentoFiscal;

    @Getter
    @Setter
    private String fiscalId;

    @Getter
    @Setter
    private String name;

    @Getter
    @Setter
    private String surname;

    @Getter
    @Setter
    private String secondSurname;

    @Getter
    @Setter
    private ContactInformation contactInformation;

    @Getter
    @Setter
    private Address address;

    @Getter
    @Setter
    private BankInformation bankInformation;

    @Getter
    @Setter
    private Date activateDate;

    @Getter
    @Setter
    private EstadoCliente status;

    @Getter
    @Setter
    private String nationality;

    @Getter
    @Setter
    @DBRef
    private Domain domain;
}
