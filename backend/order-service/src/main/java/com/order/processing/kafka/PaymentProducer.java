package com.order.processing.kafka;

import org.springframework.kafka.core.KafkaTemplate;

import org.springframework.stereotype.Service;

import com.order.processing.dto.PaymentEvent;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class PaymentProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;


    public void sendPayment(PaymentEvent event) {

        kafkaTemplate.send(
                "payment-topic",
                event
        );

    }

}