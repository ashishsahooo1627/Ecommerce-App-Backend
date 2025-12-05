package com.example.Ecommerce_Demo.Service;

import com.example.Ecommerce_Demo.Model.Product;
import com.example.Ecommerce_Demo.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;
    public List<Product> getAllProduct() {
        return  productRepo.findAll();
    }

    public Product getProductById(Long productId) {

        return productRepo.findById(productId).orElseThrow(()->new RuntimeException("product not found..........."));
    }

    public void deleteProductById(Long productId) {
        productRepo.deleteById(productId);
    }

    public Product addProduct(Product product) {
        return productRepo.save(product);
    }
}
