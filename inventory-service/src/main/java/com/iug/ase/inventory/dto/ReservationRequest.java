package com.iug.ase.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ReservationRequest {

    @NotBlank(message = "productId is required")
    private String productId;

    @NotBlank(message = "orderId is required")
    private String orderId;

    @Min(value = 1, message = "quantity must be at least 1")
    private int quantity;

    public ReservationRequest() {}

    public ReservationRequest(String productId, String orderId, int quantity) {
        this.productId = productId;
        this.orderId = orderId;
        this.quantity = quantity;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
