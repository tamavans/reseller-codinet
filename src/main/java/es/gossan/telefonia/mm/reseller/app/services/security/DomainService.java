package es.gossan.telefonia.mm.reseller.app.services.security;

import java.util.List;
import java.util.Optional;

import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;

public interface DomainService {

    void save(Domain domain);

    Optional<Domain> findById(String id);

    List<Domain> findAll();

    List<Domain> find(Domain domain);

    void delete(String id);
}
