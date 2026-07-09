package com.order.processing.controller;

import org.springframework.web.bind.annotation.*;

import com.order.processing.dto.PaymentRequest;
import com.order.processing.dto.PaymentResponse;
import com.order.processing.service.PaymentService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;


    @PostMapping("/process")
    public PaymentResponse process(@RequestBody PaymentRequest request) {

        return paymentService.processPayment(request);

    }


    @PostMapping("/webhook")
    public PaymentResponse webhook(@RequestBody PaymentRequest request) {

        return paymentService.paymentWebhook(request);

    }

}