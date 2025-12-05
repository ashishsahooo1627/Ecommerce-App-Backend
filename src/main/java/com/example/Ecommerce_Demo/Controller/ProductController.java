package com.example.Ecommerce_Demo.Controller;

import com.example.Ecommerce_Demo.Model.Product;
import com.example.Ecommerce_Demo.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/getAll")
    public List<Product> getAllProduct(){

        return productService.getAllProduct();

    }

    @GetMapping("/{productId}")
    public Product getProductById(@PathVariable Long productId){

        return productService.getProductById(productId);
    }

    @PostMapping("/addProduct")
    public Product AddProduct(@RequestBody Product product){

        return productService.addProduct(product);
    }


    @DeleteMapping("/{productId}")
    public void deleteProductById(@PathVariable Long productId){

        productService.deleteProductById(productId);
    }
}
