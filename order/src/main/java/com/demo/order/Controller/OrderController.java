package com.demo.order.Controller;


import com.demo.order.Entity.OrderEvent;
import com.demo.order.Service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderEvent> order(@RequestParam String order) {
        OrderEvent event=orderService.processOrder(order);
        return new ResponseEntity<>(event, HttpStatus.CREATED);
    }
}
