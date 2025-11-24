package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private InventoryService inventoryService;

    @InjectMocks
    private OrderService orderService;

    @Test
    void testPlaceOrderInStock() {
        when(inventoryService.isInStock("P123")).thenReturn(true);
        String result = orderService.placeOrder("P123", 5);
        assertEquals("Order placed for product P123", result);
        verify(inventoryService, times(1)).isInStock("P123");
    }

    @Test
    void testPlaceOrderInvalidQuantity() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder("P123", 0));

        assertEquals("Quantity must be positive", ex.getMessage());

        verify(inventoryService, never()).isInStock(anyString());
    }
}