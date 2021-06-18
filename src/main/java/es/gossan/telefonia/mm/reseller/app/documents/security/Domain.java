package es.gossan.telefonia.mm.reseller.app.documents.security;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Document
@NoArgsConstructor
@AllArgsConstructor
public class Domain {

    @Id
    @Getter
    @Setter
    public String id;

    @Getter
    @Setter
    private String name;

    @Getter
    @Setter
    private ConnectionData connectionData;

    @Getter
    @Setter
    private String pathCDRS;
}
