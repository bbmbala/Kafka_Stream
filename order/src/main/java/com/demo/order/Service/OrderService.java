package com.demo.order.Service;


import com.demo.order.Entity.OrderEvent;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private static int orderId = 1;
    private final StreamBridge streamBridge;

    public OrderService(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public OrderEvent processOrder(String order) {
        OrderEvent event=OrderEvent.builder()
                .orderId(orderId++)
                .productName("p1")
                .quantity((int) (Math.random()*10+1))
                .price(1000)
                .build();
        streamBridge.send("processOrder-out-0", event);
        System.out.println("order sent to topic");
        return event;
    }
}
