package fr.alten.productservice.domain.model;


import java.util.Date;

public record Product(
     Long id,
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
