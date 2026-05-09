package com.cutiee.foodmap.controller;

import com.cutiee.foodmap.entity.Payment;
import com.cutiee.foodmap.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@CrossOrigin
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Make payment
    @PostMapping("/create")
    public Payment createPayment(@RequestParam Long orderId,
                                 @RequestParam Double amount) {

        return paymentService.createPayment(orderId, amount);
    }
}