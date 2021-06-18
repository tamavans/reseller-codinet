package es.gossan.telefonia.mm.reseller.app.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import es.gossan.telefonia.mm.reseller.app.documents.Customer;

public interface CustomerRepository extends MongoRepository<Customer, String> {
}
