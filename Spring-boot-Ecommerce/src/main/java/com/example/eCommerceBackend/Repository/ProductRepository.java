package com.example.eCommerceBackend.repository;

import com.example.eCommerceBackend.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
