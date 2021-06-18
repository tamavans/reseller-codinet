package es.gossan.telefonia.mm.reseller.app.documents.security;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
public class Login {

    @Getter
    @Setter
    private String username;

    @Getter
    @Setter
    private String password;
}