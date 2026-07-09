package com.order.processing.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class DashboardResponse {

    private Long totalOrders;

    private Long pendingOrders;

    private Long confirmedOrders;

    private Long failedOrders;

    private BigDecimal totalRevenue;

}