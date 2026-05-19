package com.tissue.tissuecompany.service;

import com.tissue.tissuecompany.entity.TissueOrder;
import com.tissue.tissuecompany.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private com.tissue.tissuecompany.repository.CustomerRepository customerRepository;

    public TissueOrder createOrder(com.tissue.tissuecompany.dto.OrderRequestDTO dto) {
        TissueOrder order = new TissueOrder();
        order.setProductName(dto.getProductName());
        order.setTissueQuantity(dto.getTissueQuantity());
        order.setTotalPrice(dto.getTotalPrice());
        order.setDeliveryStatus("PENDING");
        order.setOrderDate(java.time.LocalDateTime.now());

        Optional<com.tissue.tissuecompany.entity.Customer> customerOpt = customerRepository.findByTokenNumber(dto.getTokenNumber());
        if (customerOpt.isPresent()) {
            order.setCustomer(customerOpt.get());
        } else {
            throw new RuntimeException("Customer not found for token: " + dto.getTokenNumber());
        }
        return orderRepository.save(order);
    }

    public List<TissueOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<TissueOrder> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public boolean updateOrderStatus(Long id, String status) {
        Optional<TissueOrder> orderOptional = orderRepository.findById(id);
        if (orderOptional.isPresent()) {
            TissueOrder order = orderOptional.get();
            order.setDeliveryStatus(status);
            if ("DELIVERED".equals(status)) {
                order.setDeliveryDate(java.time.LocalDateTime.now());
            }
            orderRepository.save(order);
            return true;
        }
        return false;
    }

    public List<TissueOrder> getOrdersByToken(String tokenNumber) {
        return orderRepository.findByCustomer_TokenNumber(tokenNumber);
    }

    public List<TissueOrder> getDailyOrders() {
        java.time.LocalDate today = java.time.LocalDate.now();
        return orderRepository.findAll().stream()
            .filter(o -> o.getOrderDate() != null && o.getOrderDate().toLocalDate().isEqual(today))
            .collect(java.util.stream.Collectors.toList());
    }

    public List<TissueOrder> getMonthlyOrders() {
        java.time.LocalDate today = java.time.LocalDate.now();
        int month = today.getMonthValue();
        int year = today.getYear();
        return orderRepository.findAll().stream()
            .filter(o -> o.getOrderDate() != null && 
                         o.getOrderDate().getYear() == year && 
                         o.getOrderDate().getMonthValue() == month)
            .collect(java.util.stream.Collectors.toList());
    }

    public Optional<TissueOrder> submitReview(Long orderId, Integer rating, String comment) {
        Optional<TissueOrder> orderOptional = orderRepository.findById(orderId);
        if (orderOptional.isPresent()) {
            TissueOrder order = orderOptional.get();
            if ("DELIVERED".equals(order.getDeliveryStatus())) {
                order.setReviewRating(rating);
                order.setReviewComment(comment);
                return Optional.of(orderRepository.save(order));
            }
        }
        return Optional.empty();
    }
}