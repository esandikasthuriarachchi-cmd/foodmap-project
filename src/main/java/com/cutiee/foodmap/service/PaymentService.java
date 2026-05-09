package com.cutiee.foodmap.service;

import com.cutiee.foodmap.entity.Order;
import com.cutiee.foodmap.entity.Payment;
import com.cutiee.foodmap.repository.OrderRepository;
import com.cutiee.foodmap.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderRepository orderRepository) {

        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    // Create payment
    public Payment createPayment(Long orderId, Double amount) {

        Order order = orderRepository.findById(orderId).orElseThrow();

        Payment payment = new Payment();

        payment.setOrder(order);
        payment.setAmount(amount);
        payment.setStatus("COMPLETED");

        return paymentRepository.save(payment);
    }
}