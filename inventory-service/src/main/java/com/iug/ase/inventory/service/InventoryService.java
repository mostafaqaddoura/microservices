package com.iug.ase.inventory.service;

import com.iug.ase.inventory.dto.InventoryResponse;
import com.iug.ase.inventory.dto.ReservationRequest;
import com.iug.ase.inventory.exception.ProductNotFoundException;
import com.iug.ase.inventory.exception.InsufficientStockException;
import com.iug.ase.inventory.model.InventoryItem;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class InventoryService {

    private final Map<String, InventoryItem> inventoryStore = new HashMap<>();

    public InventoryService() {
        // Seed with sample data
        inventoryStore.put("P001", new InventoryItem("P001", "HP Laptop 15",     "Electronics", 1205.00, 14, "A-12"));
        inventoryStore.put("P002", new InventoryItem("P002", "Dell Monitor 24\"", "Electronics",  320.00, 30, "B-07"));
        inventoryStore.put("P003", new InventoryItem("P003", "Logitech Keyboard", "Peripherals",   75.00, 50, "C-03"));
        inventoryStore.put("P004", new InventoryItem("P004", "USB-C Hub",         "Accessories",   45.00,  8, "C-11"));
        inventoryStore.put("P005", new InventoryItem("P005", "Gaming Chair",      "Furniture",    350.00,  5, "D-01"));
    }

    // Public API

    public InventoryResponse checkStock(String productId, int requestedQty) {
        InventoryItem item = findOrThrow(productId);
        boolean available = item.getQuantity() >= requestedQty;
        String msg = available
                ? "Stock is sufficient"
                : "Insufficient stock. Available: " + item.getQuantity();

        return buildResponse(item, requestedQty, available, msg);
    }
    public InventoryResponse reserveStock(ReservationRequest request) {
        InventoryItem item = findOrThrow(request.getProductId());

        if (item.getQuantity() < request.getQuantity()) {
            throw new InsufficientStockException(
                "Cannot reserve " + request.getQuantity() +
                " units of product " + request.getProductId() +
                ". Only " + item.getQuantity() + " available."
            );
        }

        item.setQuantity(item.getQuantity() - request.getQuantity());

        return buildResponse(item, request.getQuantity(), true, "Stock reserved successfully");
    }

    public List<InventoryItem> getAllItems() {
        return List.copyOf(inventoryStore.values());
    }

    public InventoryItem getItem(String productId) {
        return findOrThrow(productId);
    }

    // Private Helpers

    private InventoryItem findOrThrow(String productId) {
        InventoryItem item = inventoryStore.get(productId);
        if (item == null) {
            throw new ProductNotFoundException("Product not found: " + productId);
        }
        return item;
    }

    private InventoryResponse buildResponse(InventoryItem item, int requestedQty,
                                            boolean available, String message) {
        return new InventoryResponse(
            item.getProductId(),
            item.getProductName(),
            item.getCategory(),
            item.getPrice(),
            item.getQuantity(),
            requestedQty,
            available,
            item.getWarehouseLocation(),
            message
        );
    }
}
