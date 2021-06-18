package es.gossan.telefonia.mm.reseller.app.repositories.security;

import org.springframework.data.mongodb.repository.MongoRepository;

import es.gossan.telefonia.mm.reseller.app.documents.security.User;

public interface UserRepository extends MongoRepository<User, String> {
}
