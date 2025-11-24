package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.stream.Stream;

@SpringBootTest
class OrderServiceIntegrationTest {

    static String hello;

    @Autowired
    private OrderService orderService;

    @MockBean
    private InventoryService inventoryService;

    @BeforeAll
    static void testBeforeAll() {
        hello = "Hello World!";
        System.out.println(hello);
    }

    @Test
    void testPlaceOrderInStock() {
        when(inventoryService.isInStock("P123")).thenReturn(true);
        String result = orderService.placeOrder("P123", 5);
        assertEquals("Order placed for product P123", result);
        verify(inventoryService, times(1)).isInStock("P123");
    }

    @ParameterizedTest
    @MethodSource("orderProvider")
    void testPlaceOrderInStock2(Order order) {
        when(inventoryService.isInStock(order.productId())).thenReturn(true);
        String result = orderService.placeOrder(order.productId(), order.quantity());
        assertEquals("Order placed for product " + order.productId(), result);
        verify(inventoryService, times(1)).isInStock(order.productId());
    }

    static Stream<Order> orderProvider() {
        return Stream.of(
                new Order("P123", 5),
                new Order("P134", 15),
                new Order("P16743", 35),
                new Order("P153", 50));
    }

}