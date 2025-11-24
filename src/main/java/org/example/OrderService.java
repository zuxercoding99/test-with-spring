package org.example;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final InventoryService inventoryService;

    public OrderService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public String placeOrder(String productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (inventoryService.isInStock(productId)) {
            return "Order placed for product " + productId;
        } else {
            return "Product " + productId + " is out of stock";
        }
    }
}