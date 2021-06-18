package es.gossan.telefonia.mm.reseller.app.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import es.gossan.telefonia.mm.reseller.app.documents.Line;

public interface LineRepository extends MongoRepository<Line, String> {
}
