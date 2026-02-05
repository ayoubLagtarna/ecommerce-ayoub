package fr.alten.productservice.infrastructure.adapter.in.rest.dto;

import fr.alten.productservice.domain.model.InventoryStatus;

import java.util.Date;

public record ProductDTO(Long id,
                         String code,
                         String name,
                         String description,
                         String image,
                         String category,
                         Double price,
                         Integer quantity,
                         String internalReference,
                         Long shellId,
                         InventoryStatus inventoryStatus,
                         Double rating,
                         Date createdAt,
                         Date updatedAt) {
}
