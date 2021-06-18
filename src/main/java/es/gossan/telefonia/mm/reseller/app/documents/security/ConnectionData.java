package es.gossan.telefonia.mm.reseller.app.documents.security;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder(toBuilder = true)
@Document
@NoArgsConstructor
@AllArgsConstructor
public class ConnectionData {

    @Id
    @Getter
    @Setter
    public String id;

    @Getter
    @Setter
    private String branchId;
    @Getter
    @Setter
    private String posId;
    @Getter
    @Setter
    private String resellerId;
    @Getter
    @Setter
    private String resellerPin;
}
