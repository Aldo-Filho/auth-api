package io.github.aldofilho.authapi.controllers;

import io.github.aldofilho.authapi.dtos.PatchProductRequest;
import io.github.aldofilho.authapi.dtos.PostProductRequest;
import io.github.aldofilho.authapi.filters.ProductFilter;
import io.github.aldofilho.authapi.models.ProductModel;
import io.github.aldofilho.authapi.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService service;

    @GetMapping("/search")
    public ResponseEntity<List<ProductModel>> search(ProductFilter filter) {
        return ResponseEntity.ok(service.search(filter));
    }

    @PostMapping
    public ResponseEntity<ProductModel> register(@RequestBody @Valid PostProductRequest data) {
        ProductModel product = service.register(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductModel> update(
            @Valid @PathVariable Integer id,
            @RequestBody PatchProductRequest data
    ) {
        ProductModel product = service.update(id, data);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductModel> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
