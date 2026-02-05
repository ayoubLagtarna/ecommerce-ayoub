package fr.alten.productservice.application.usecase;

import fr.alten.productservice.domain.model.Product;
import java.util.Optional;

public interface IGetProductUseCase {

    Optional<Product> getProductById(Long id);
}
