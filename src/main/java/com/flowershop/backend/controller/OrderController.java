package com.flowershop.backend.controller;

import com.flowershop.backend.entity.Order;
import com.flowershop.backend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public Order placeOrder(@RequestBody(required = false) Map<String, Object> body, Authentication auth) {
        if (auth == null) throw new RuntimeException("User not authenticated");

        Order order = new Order();
        if (body != null) {
            Object addressObj = body.get("address");
            if (addressObj instanceof Map) {
                Map<?, ?> addr = (Map<?, ?>) addressObj;
                order.setAddress(addr.get("street") + ", " + addr.get("city") + " - " + addr.get("pincode") + ", Ph: " + addr.get("phone"));
            } else if (addressObj instanceof String) {
                order.setAddress((String) addressObj);
            }
            if (body.get("customerName") != null) order.setCustomerName((String) body.get("customerName"));
            if (body.get("paymentMethod") != null) order.setPaymentMethod((String) body.get("paymentMethod"));
        }
        if (order.getCustomerName() == null) order.setCustomerName(auth.getName());
        if (order.getAddress() == null) order.setAddress("Not provided");

        return orderService.placeOrder(order, auth.getName());
    }

    @GetMapping
    public List<Order> getAllOrders() { return orderService.getAllOrders(); }

    @GetMapping("/my")
    public List<Order> getMyOrders(Authentication auth) {
        if (auth == null) throw new RuntimeException("User not authenticated");
        return orderService.getOrdersByUser(auth.getName());
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return orderService.updateStatus(id, body.get("status"));
    }
}
