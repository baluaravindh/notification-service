package com.balu.notification_service.consumer;

import com.balu.notification_service.dto.OrderMessageDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderNotificationConsumer {

    @Value("${rabbitmq.queue.order}")
    private String orderQueue;

    @RabbitListener(queues = "${rabbitmq.queue.order}")
    public void consumeOrderMessage(OrderMessageDto message) {
        log.info("===========================================");
        log.info("ORDER NOTIFICATION RECEIVED");
        log.info("===========================================");
        log.info("Order ID     : {}", message.getOrderId());
        log.info("User ID      : {}", message.getUserId());
        log.info("Total Amount : ₹{}", message.getTotalAmount());
        log.info("Items Count  : {}", message.getItemCount());
        log.info("Address      : {}", message.getShippingAddress());
        log.info("===========================================");

        // Simulating email notification
        log.info("✅ Email sent to user {} for Order #{}", message.getUserId(), message.getOrderId());
        log.info("✅ SMS sent for Order #{} - Total: ₹{}", message.getOrderId(), message.getTotalAmount());
    }
}
