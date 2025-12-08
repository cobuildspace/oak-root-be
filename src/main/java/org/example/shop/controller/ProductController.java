package org.example.shop.controller;
import lombok.RequiredArgsConstructor;
import org.example.shop.dto.ProductDto;
import org.example.shop.model.Product;
import org.example.shop.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @GetMapping
    public List<Product> getAll() { return service.getAllProducts(); }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
       Product product = service.getProductById(id);
       return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody ProductDto product) {
        Product created = service.addProduct(product.toProduct(), product.categoryId);
        return ResponseEntity.created(URI.create("/api/products/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody ProductDto product) {
        Product updated = service.updateProduct(id, product.toProduct(), product.categoryId);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
       service.deleteProduct(id);
       return ResponseEntity.noContent().build();
    }
}
