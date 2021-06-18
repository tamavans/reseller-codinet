package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.Optional;

import org.springframework.security.core.Authentication;

import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;

public interface AuthenticationService {
    Authentication authentication();

    Optional<Domain> domain();

    boolean hasPermission(AuthoritiesEnum permission);
}
