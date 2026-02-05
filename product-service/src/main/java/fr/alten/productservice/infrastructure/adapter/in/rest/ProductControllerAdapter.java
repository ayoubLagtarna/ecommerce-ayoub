package fr.alten.productservice.infrastructure.adapter.in.rest;

import fr.alten.productservice.application.port.in.ProductControllerPort;
import fr.alten.productservice.infrastructure.adapter.in.rest.dto.ProductDTO;
import fr.alten.productservice.infrastructure.adapter.in.rest.mapper.ProductWebMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ProductControllerAdapter {

    private final ProductControllerPort productControllerPort;
    private ProductWebMapper mapper;

    public Optional<ProductDTO> getProductById(Long id) {
        return productControllerPort.getProductById(id).map(mapper::toDTO);
    }

    public List<ProductDTO> getAllProducts() {
        return productControllerPort.getAllProducts().stream().map(mapper::toDTO).toList();
    }





}
