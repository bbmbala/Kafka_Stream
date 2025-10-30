package com.demo.order.Entity;


import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {
    private int orderId;
    private String productName;
    private int quantity;
    private double price;
}
