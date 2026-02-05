package fr.alten.productservice.infrastructure.adapter.in.rest;

import fr.alten.productservice.infrastructure.adapter.in.rest.dto.ProductDTO;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/api/products")
public class ProductController {

    private ProductControllerAdapter adapter;

    public ProductController(ProductControllerAdapter adapter) {
        this.adapter = adapter;
    }

    @Secured("USER")
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        log.info("GET /api/products - Fetching All Products");
        return ResponseEntity.ok(adapter.getAllProducts());
    }
    @Secured("ADMIN")
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        log.info("GET /api/products/{} - Fetching product", id);
        return adapter.getProductById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

}
