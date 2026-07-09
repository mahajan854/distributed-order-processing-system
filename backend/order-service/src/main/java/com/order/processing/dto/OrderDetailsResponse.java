package com.order.processing.dto;

import java.util.List;

import com.order.processing.entity.Order;
import com.order.processing.entity.OrderHistory;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class OrderDetailsResponse {

    private Order order;

    private List<OrderHistory> history;

}