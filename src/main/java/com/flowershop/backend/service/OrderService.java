package com.flowershop.backend.service;

import com.flowershop.backend.entity.*;
import com.flowershop.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private CartItemRepository cartItemRepository;

    @Autowired(required = false)
    private EmailService emailService;

    public Order placeOrder(Order order, String userEmail) {
        List<CartItem> cartItems = cartItemRepository.findAll();
        if (cartItems.isEmpty()) throw new RuntimeException("Cart is empty");

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems) {
            OrderItem item = new OrderItem();
            item.setProductId(cartItem.getProductId());
            item.setProductName(cartItem.getProductName() != null ? cartItem.getProductName() : "Unknown");
            item.setSize(cartItem.getSize());
            item.setPrice(cartItem.getPrice());
            item.setQuantity(cartItem.getQuantity());
            item.setOrder(order);
            orderItems.add(item);
            total += cartItem.getPrice() * cartItem.getQuantity();
        }

        order.setItems(orderItems);
        order.setTotalAmount(total);
        order.setUserEmail(userEmail);
        order.setStatus("PENDING");

        Order savedOrder = orderRepository.save(order);
        cartItemRepository.deleteAll();

        if (emailService != null) {
            emailService.sendOrderConfirmation(userEmail, savedOrder.getId(), total);
        }

        return savedOrder;
    }

    public List<Order> getAllOrders() { return orderRepository.findAll(); }

    public List<Order> getOrdersByUser(String email) { return orderRepository.findByUserEmail(email); }

    public Order updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
