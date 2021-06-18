package es.gossan.telefonia.mm.reseller.app.repositories.security;

import org.springframework.data.mongodb.repository.MongoRepository;

import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;

public interface DomainRepository extends MongoRepository<Domain, String> {
}
