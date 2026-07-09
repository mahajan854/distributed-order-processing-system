package com.order.processing.dto;

import lombok.Data;


@Data
public class PaymentRequest {

    private Long orderId;

    private String transactionId;

}