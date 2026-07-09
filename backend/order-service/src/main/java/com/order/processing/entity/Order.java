package com.order.processing.entity;


import com.order.processing.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long userId;


    private Long productId;


    private Integer quantity;


    private BigDecimal totalAmount;


    @Enumerated(EnumType.STRING)
    private OrderStatus status;


    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;

}