package com.order.processing.dto;


import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class OrderResponse {


    private Long orderId;

    private String status;

    private String message;


}