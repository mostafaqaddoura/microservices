package com.iug.ase.inventory.controller;

import com.iug.ase.inventory.dto.InventoryResponse;
import com.iug.ase.inventory.dto.ReservationRequest;
import com.iug.ase.inventory.model.InventoryItem;
import com.iug.ase.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public ResponseEntity<List<InventoryItem>> getAllItems() {
        return ResponseEntity.ok(inventoryService.getAllItems());
    }

    @GetMapping("/{productId}")
    public ResponseEntity<InventoryItem> getItem(@PathVariable String productId) {
        return ResponseEntity.ok(inventoryService.getItem(productId));
    }

    @GetMapping("/{productId}/check")
    public ResponseEntity<InventoryResponse> checkStock(
            @PathVariable String productId,
            @RequestParam(defaultValue = "1") int requestedQty) {

        return ResponseEntity.ok(inventoryService.checkStock(productId, requestedQty));
    }

    @PostMapping("/reserve")
    public ResponseEntity<InventoryResponse> reserveStock(
            @Valid @RequestBody ReservationRequest request) {

        return ResponseEntity.ok(inventoryService.reserveStock(request));
    }
}
