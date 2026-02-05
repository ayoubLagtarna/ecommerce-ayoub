package fr.alten.productservice.infrastructure.adapter.out.persistence;

import fr.alten.productservice.application.port.out.ProductRepositoryPort;
import fr.alten.productservice.domain.model.Product;
import fr.alten.productservice.infrastructure.adapter.out.persistence.entity.ProductEntity;
import fr.alten.productservice.infrastructure.adapter.out.persistence.mapper.ProductPersistenceMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductRepository jpaRepository;
    private final ProductPersistenceMapper mapper;

    @Override
    public List<Product> getAllProducts() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    /* TODO Add the rest of abstracts methodes on Interfaces and implements
        them here save, update, delete ... */
}
