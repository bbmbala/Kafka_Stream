package com.demo.payment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Configuration
public class PaymentService {

    @Bean
    public Function<OrderEvent,OrderEvent> processPayment(){
        return orderEvent->{
            System.out.println("In processPayment "+orderEvent);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            OrderEvent paymentEvent = OrderEvent.builder()
                    .orderId(orderEvent.getOrderId())
                    .price(orderEvent.getPrice())
                    .productName(orderEvent.getProductName()+" PAID")
                    .quantity(orderEvent.getQuantity())
                    .build();
            return paymentEvent;
        };
    }
}
