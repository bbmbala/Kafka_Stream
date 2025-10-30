package com.demo.notification;


import lombok.Builder;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Service
public class NotificationService {
    private final SimpMessagingTemplate messagingTemplate;

    public NotificationService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Bean
    public Consumer<OrderEvent> sendNotification() {
        return event -> {
            System.out.println("Notification sent "+event);
            messagingTemplate.convertAndSend("/topic/notification", event);
        };
    }
    @Bean
    public Consumer<OrderEvent> sendNotificationPayment() {
        return event -> {
            System.out.println("Notification sent "+event);
            messagingTemplate.convertAndSend("/topic/notification", event);
        };
    }
}
