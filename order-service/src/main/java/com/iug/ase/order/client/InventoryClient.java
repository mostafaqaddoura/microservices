package com.iug.ase.order.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Map;
@Component
public class InventoryClient {

    private final RestTemplate restTemplate;
    private final String inventoryBaseUrl;

    public InventoryClient(RestTemplate restTemplate,
                           @Value("${inventory.service.url}") String inventoryBaseUrl) {
        this.restTemplate = restTemplate;
        this.inventoryBaseUrl = inventoryBaseUrl;
    }
    @SuppressWarnings("unchecked")
    public Map<String, Object> checkStock(String productId, int requestedQty) {
        String url = inventoryBaseUrl + "/api/inventory/" + productId
                + "/check?requestedQty=" + requestedQty;
        try {
            return restTemplate.getForObject(url, Map.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }
    @SuppressWarnings("unchecked")
    public Map<String, Object> reserveStock(String productId, String orderId, int quantity) {
        String url = inventoryBaseUrl + "/api/inventory/reserve";
        Map<String, Object> request = Map.of(
            "productId", productId,
            "orderId",   orderId,
            "quantity",  quantity
        );
        return restTemplate.postForObject(url, request, Map.class);
    }
}
