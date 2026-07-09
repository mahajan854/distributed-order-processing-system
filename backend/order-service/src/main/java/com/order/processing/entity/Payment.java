package com.order.processing.entity;


import com.order.processing.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long orderId;


    @Column(unique = true)
    private String transactionId;


    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

}