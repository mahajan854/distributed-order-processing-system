package com.order.processing.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class OrderRequest {


    @NotNull
    private Long userId;


    @NotNull
    private Long productId;


    @Min(1)
    private Integer quantity;


}