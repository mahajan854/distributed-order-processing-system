package com.order.processing.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.order.processing.entity.Order;
import com.order.processing.entity.Product;

import com.order.processing.enums.OrderStatus;

import com.order.processing.repository.OrderRepository;
import com.order.processing.repository.ProductRepository;

import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class OrderScheduler {


    private final OrderRepository orderRepository;


    private final ProductRepository productRepository;



    @Scheduled(fixedRate = 60000)
    public void cancelPendingOrders() {


        List<Order> orders = orderRepository
                .findByStatusAndCreatedAtBefore(
                        OrderStatus.PAYMENT_PENDING,
                        LocalDateTime.now().minusMinutes(15)
                );



        for(Order order : orders) {


            order.setStatus(OrderStatus.CANCELLED);



            Product product = productRepository
                    .findById(order.getProductId())
                    .orElse(null);



            if(product != null) {


                product.setStock(
                        product.getStock()
                        + order.getQuantity()
                );


                productRepository.save(product);

            }


            orderRepository.save(order);

        }

    }

}