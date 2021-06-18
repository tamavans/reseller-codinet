package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.dto.security.GossanUserDetails;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    @Override
    public Authentication authentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    @Override
    public Optional<Domain> domain() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            if (auth.getPrincipal() instanceof GossanUserDetails) {
                GossanUserDetails user = (GossanUserDetails) auth.getPrincipal();
                if (user.getDomain() != null)
                    return Optional.of(user.getDomain());
            }
        }
        return Optional.empty();
    }

    public boolean hasPermission(AuthoritiesEnum permission) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            return auth.getAuthorities().stream().filter(p -> permission.name().equalsIgnoreCase(p.getAuthority())).count() > 0;
        }
        return false;
    }

}
