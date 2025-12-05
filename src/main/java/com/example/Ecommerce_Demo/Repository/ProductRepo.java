package com.example.Ecommerce_Demo.Repository;

import com.example.Ecommerce_Demo.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepo extends JpaRepository<Product,Long> {

    Optional<Product> findByName(String productName);
}
