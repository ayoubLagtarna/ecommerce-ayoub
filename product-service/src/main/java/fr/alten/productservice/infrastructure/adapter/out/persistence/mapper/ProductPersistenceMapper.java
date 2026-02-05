package fr.alten.productservice.infrastructure.adapter.out.persistence.mapper;

import fr.alten.productservice.domain.model.Product;
import fr.alten.productservice.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductPersistenceMapper {

    /**
     * Map from domain Product to JPA ProductEntity
     */
    ProductEntity toEntity(Product product);

    /**
     * Map from JPA ProductEntity to domain Product
     */
    Product toDomain(ProductEntity entity);
}
