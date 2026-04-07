package com.flowershop.backend.service;

import com.flowershop.backend.dto.ReportDTO;
import com.flowershop.backend.repository.OrderRepository;
import com.flowershop.backend.repository.ProductRepository;
import com.flowershop.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    public ReportDTO getReport() {
        ReportDTO dto = new ReportDTO();
        dto.setTotalOrders(orderRepository.count());
        dto.setTotalRevenue(orderRepository.getTotalRevenue() != null ? orderRepository.getTotalRevenue() : 0);
        dto.setTotalUsers(userRepository.count());
        dto.setTotalProducts(productRepository.count());
        return dto;
    }
}
