package es.gossan.telefonia.mm.reseller.app.dto.security;

import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import lombok.Builder;
import lombok.Getter;

@Builder
public class GossanUserDetails implements UserDetails {

    /**
     * 
     */
    private static final long serialVersionUID = 2155900430394462664L;

    @Getter
    private String username;
    @Getter
    private String password;
    @Getter
    private boolean accountNonExpired;
    @Getter
    private boolean accountNonLocked;
    @Getter
    private boolean credentialsNonExpired;
    @Getter
    private boolean enabled;
    @Getter
    private List<GrantedAuthority> authorities;
    @Getter
    private Domain domain;

}
