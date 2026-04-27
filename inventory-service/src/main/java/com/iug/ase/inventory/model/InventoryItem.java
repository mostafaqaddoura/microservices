package com.iug.ase.inventory.model;

public class InventoryItem {

    private String productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;
    private String warehouseLocation;

    public InventoryItem() {}

    public InventoryItem(String productId, String productName, String category,
                         double price, int quantity, String warehouseLocation) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.warehouseLocation = warehouseLocation;
    }

    // Getters & Setters

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getWarehouseLocation() { return warehouseLocation; }
    public void setWarehouseLocation(String warehouseLocation) { this.warehouseLocation = warehouseLocation; }
}
