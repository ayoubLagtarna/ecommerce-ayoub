package fr.alten.productservice.application.usecase;

import fr.alten.productservice.domain.model.Product;
import java.util.List;

public interface IGetAllProductsUseCase {

    List<Product> getAllProducts();
}
