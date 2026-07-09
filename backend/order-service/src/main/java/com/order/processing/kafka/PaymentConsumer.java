package com.order.processing.kafka;

import org.springframework.kafka.annotation.KafkaListener;

import org.springframework.stereotype.Service;

import com.order.processing.dto.PaymentEvent;
import com.order.processing.dto.PaymentRequest;

import com.order.processing.service.PaymentService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class PaymentConsumer {

    private final PaymentService paymentService;


    @KafkaListener(
            topics = "payment-topic",
            groupId = "payment-group"
    )
    public void consume(PaymentEvent event) {


        PaymentRequest request = new PaymentRequest();

        request.setOrderId(event.getOrderId());

        request.setTransactionId(event.getTransactionId());


        paymentService.processPayment(request);

    }

}