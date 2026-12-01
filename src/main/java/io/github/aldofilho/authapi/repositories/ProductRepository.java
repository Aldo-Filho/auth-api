package io.github.aldofilho.authapi.repositories;

import io.github.aldofilho.authapi.models.ProductModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProductRepository extends JpaRepository<ProductModel, Integer>, JpaSpecificationExecutor<ProductModel> {
    boolean existsByName(@NotBlank String name);

    boolean existsByNameAndIdNot(@Size(min = 1, max = 100) String name, Integer id);
}
