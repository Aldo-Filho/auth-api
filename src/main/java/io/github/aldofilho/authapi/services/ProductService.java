package io.github.aldofilho.authapi.services;

import io.github.aldofilho.authapi.dtos.PatchProductRequest;
import io.github.aldofilho.authapi.dtos.PostProductRequest;
import io.github.aldofilho.authapi.exceptions.ArgumentNotValidException;
import io.github.aldofilho.authapi.exceptions.ResourceAlreadyExistsException;
import io.github.aldofilho.authapi.exceptions.ResourceNotFoundException;
import io.github.aldofilho.authapi.filters.ProductFilter;
import io.github.aldofilho.authapi.models.ProductModel;
import io.github.aldofilho.authapi.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository repository;

    public List<ProductModel> search(ProductFilter filter) {
        Specification<ProductModel> spec = Specification.allOf();

        if (filter.name() != null && !filter.name().isBlank()) {
            spec = spec.and(
                    (root, query, cb) ->
                            cb.like(cb.lower(root.get("name")), "%" + filter.name().toLowerCase() + "%")
            );
        }
        return repository.findAll(spec);
    }

    @Transactional
    public ProductModel register(PostProductRequest data) {
        if (repository.existsByName(data.name())) {
            throw new ResourceAlreadyExistsException("Product already exists");
        }
        ProductModel product = new ProductModel(
                data.name(),
                data.description() == null || data.description().isBlank() ? null : data.description(),
                data.cost(),
                data.price()
        );
        return repository.save(product);
    }

    @Transactional
    public ProductModel update(Integer id, PatchProductRequest data) {
        ProductModel product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (data.name() != null) {
            if (data.name().isBlank()) {
                throw  new ArgumentNotValidException("Name cannot be blank");
            }
            if (repository.existsByNameAndIdNot(data.name(), id)) {
                throw new ResourceAlreadyExistsException("Product already exists");
            }
            product.setName(data.name());
        }
        if (data.description() != null) {
            product.setDescription(data.description());
        }
        if (data.cost() != null) {
            product.setCost(data.cost());
        }
        if (data.price() != null) {
            product.setPrice(data.price());
        }
        return repository.save(product);
    }

    public void delete(Integer id) {
        ProductModel product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        repository.delete(product);
    }
}
