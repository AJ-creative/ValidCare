package org.ajprogramming.validcare.repository;

import org.ajprogramming.validcare.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}