package com.iug.ase.inventory.dto;

public class InventoryResponse {

    private String productId;
    private String productName;
    private String category;
    private double unitPrice;
    private int availableQty;
    private int requestedQty;
    private boolean isAvailable;
    private String warehouseLocation;
    private String message;

    public InventoryResponse() {}

    public InventoryResponse(String productId, String productName, String category,
                             double unitPrice, int availableQty, int requestedQty,
                             boolean isAvailable, String warehouseLocation, String message) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.availableQty = availableQty;
        this.requestedQty = requestedQty;
        this.isAvailable = isAvailable;
        this.warehouseLocation = warehouseLocation;
        this.message = message;
    }

    // Getters & Setters

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public int getAvailableQty() { return availableQty; }
    public void setAvailableQty(int availableQty) { this.availableQty = availableQty; }

    public int getRequestedQty() { return requestedQty; }
    public void setRequestedQty(int requestedQty) { this.requestedQty = requestedQty; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public String getWarehouseLocation() { return warehouseLocation; }
    public void setWarehouseLocation(String warehouseLocation) { this.warehouseLocation = warehouseLocation; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
