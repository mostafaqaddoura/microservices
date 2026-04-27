package com.iug.ase.order.service;

import com.iug.ase.order.client.InventoryClient;
import com.iug.ase.order.dto.CreateOrderRequest;
import com.iug.ase.order.dto.OrderResponse;
import com.iug.ase.order.exception.OrderNotFoundException;
import com.iug.ase.order.exception.ProductUnavailableException;
import com.iug.ase.order.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class OrderService {

    private final InventoryClient inventoryClient;
    private final Map<String, Order> orderStore = new HashMap<>();
    private final AtomicInteger counter = new AtomicInteger(1000);

    public OrderService(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    // Place a new order
    public OrderResponse placeOrder(CreateOrderRequest request) {
        String orderId = "ORD-" + counter.incrementAndGet();

        // Check stock
        Map<String, Object> stockInfo = inventoryClient.checkStock(
                request.getProductId(), request.getQuantity());

        if (stockInfo == null) {
            throw new ProductUnavailableException(
                "Product " + request.getProductId() + " not found in inventory.");
        }

        boolean isAvailable = Boolean.TRUE.equals(stockInfo.get("isAvailable"));

        if (!isAvailable) {
            // Create a cancelled order record
            Order cancelled = new Order(orderId, request.getCustomerId(),
                    request.getProductId(), request.getQuantity(), 0.0);
            cancelled.setStatus(Order.Status.CANCELLED);
            cancelled.setStatusReason("Insufficient stock: " + stockInfo.get("message"));
            orderStore.put(orderId, cancelled);

            throw new ProductUnavailableException(
                "Cannot place order: " + stockInfo.get("message"));
        }

        Map<String, Object> reservation = inventoryClient.reserveStock(
                request.getProductId(), orderId, request.getQuantity());

        // Compute pricing and save order
        double unitPrice = toDouble(stockInfo.get("unitPrice"));
        double totalPrice = unitPrice * request.getQuantity();

        Order order = new Order(orderId, request.getCustomerId(),
                request.getProductId(), request.getQuantity(), totalPrice);
        order.setStatus(Order.Status.CONFIRMED);
        order.setStatusReason("Order confirmed. Stock reserved at warehouse "
                + stockInfo.get("warehouseLocation"));
        orderStore.put(orderId, order);

        return toResponse(order, stockInfo, unitPrice);
    }

    // Get all orders

    public List<OrderResponse> getAllOrders() {
        List<OrderResponse> list = new ArrayList<>();
        for (Order o : orderStore.values()) {
            OrderResponse r = new OrderResponse();
            r.setOrderId(o.getOrderId());
            r.setCustomerId(o.getCustomerId());
            r.setProductId(o.getProductId());
            r.setQuantity(o.getQuantity());
            r.setTotalPrice(o.getTotalPrice());
            r.setStatus(o.getStatus().name());
            r.setStatusReason(o.getStatusReason());
            r.setCreatedAt(o.getCreatedAt());
            list.add(r);
        }
        return list;
    }

    // Get order by ID

    public OrderResponse getOrder(String orderId) {
        Order order = orderStore.get(orderId);
        if (order == null) {
            throw new OrderNotFoundException("Order not found: " + orderId);
        }
        OrderResponse r = new OrderResponse();
        r.setOrderId(order.getOrderId());
        r.setCustomerId(order.getCustomerId());
        r.setProductId(order.getProductId());
        r.setQuantity(order.getQuantity());
        r.setTotalPrice(order.getTotalPrice());
        r.setStatus(order.getStatus().name());
        r.setStatusReason(order.getStatusReason());
        r.setCreatedAt(order.getCreatedAt());
        return r;
    }

    // Private Helpers

    private OrderResponse toResponse(Order order, Map<String, Object> stockInfo, double unitPrice) {
        OrderResponse r = new OrderResponse();
        r.setOrderId(order.getOrderId());
        r.setCustomerId(order.getCustomerId());
        r.setProductId(order.getProductId());
        r.setProductName((String) stockInfo.get("productName"));
        r.setQuantity(order.getQuantity());
        r.setUnitPrice(unitPrice);
        r.setTotalPrice(order.getTotalPrice());
        r.setStatus(order.getStatus().name());
        r.setStatusReason(order.getStatusReason());
        r.setCreatedAt(order.getCreatedAt());
        return r;
    }

    private double toDouble(Object val) {
        if (val instanceof Number n) return n.doubleValue();
        try { return Double.parseDouble(val.toString()); } catch (Exception e) { return 0.0; }
    }
}
