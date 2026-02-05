package fr.alten.productservice.domain.service;

import fr.alten.productservice.application.port.in.ProductControllerPort;
import fr.alten.productservice.application.port.out.ProductRepositoryPort;
import fr.alten.productservice.domain.model.Product;
import fr.alten.productservice.infrastructure.adapter.out.persistence.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductService implements ProductControllerPort {

    private final ProductRepositoryPort port;

    @Override
    public List<Product> getAllProducts() {
        return port.getAllProducts();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return port.getProductById(id);
    }
}
