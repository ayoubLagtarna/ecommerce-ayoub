package fr.alten.productservice.domain.model;

public enum InventoryStatus {

    INSTOCK("In Stock"),
    LOWSTOCK("Low Stock"),
    OUTOFSTOCK("Out of Stock");

    private final String displayName;

    InventoryStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }


}
