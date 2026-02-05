package fr.alten.productservice.infrastructure.adapter.in.rest.mapper;

import fr.alten.productservice.domain.model.Product;
import fr.alten.productservice.infrastructure.adapter.in.rest.dto.ProductDTO;
import fr.alten.productservice.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductWebMapper {

    /**
     * Map from domain Product to DTO ProductDTO
     */
    ProductDTO toDTO(Product product);

    /**
     * Map from DTO ProductDTO to domain Product
     */
    Product toDomain(ProductDTO productDTO);
}
