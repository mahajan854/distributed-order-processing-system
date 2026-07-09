package com.order.processing.service;

import com.order.processing.dto.PaymentRequest;
import com.order.processing.dto.PaymentResponse;


public interface PaymentService {

    PaymentResponse processPayment(PaymentRequest request);

}