package es.gossan.telefonia.mm.reseller.app.documents.security;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Document
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @Getter
    @Setter
    public String id;

    @Getter
    @Setter
    @Indexed(unique = true)
    private String username;
    @Getter
    @Setter
    private String password;
    @Getter
    @Setter
    private Boolean enabled;
    @Getter
    @Setter
    private Date lastPasswordResetDate;
    @Getter
    @Setter
    private List<String> auths;
    @Getter
    @Setter
    @DBRef
    private Domain domain;
}
