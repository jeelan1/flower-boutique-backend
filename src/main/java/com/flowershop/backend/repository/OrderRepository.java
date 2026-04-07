package com.flowershop.backend.repository;

import com.flowershop.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // ✅ User order history
    List<Order> findByUserEmail(String userEmail);

    // ✅ Report: total revenue
    @Query("SELECT SUM(o.totalAmount) FROM Order o")
    Double getTotalRevenue();
}