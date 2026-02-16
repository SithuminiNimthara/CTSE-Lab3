package com.sliit.product_service.Controller;

import com.sliit.product_service.model.Product;
import com.sliit.product_service.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // POST: Create a product
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return repository.save(product);
    }

    // GET: Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // GET by ID: Find a specific product
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE: Remove a product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        repository.deleteById(id);
        return "Product with ID " + id + " has been deleted.";
    }
}
