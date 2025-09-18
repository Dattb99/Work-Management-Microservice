package com.bkacad.thuchanh.service_quanly_congviec.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserEventListener {

    @RabbitListener(queues = com.bkacad.thuchanh.service_quanly_congviec.config.RabbitConfig.QUEUE_USER_EVENTS_FOR_TASK)
    public void onUserCreated(Map<String, Object> payload) {
        System.out.println("[TaskService] nhận user.created: " + payload);
        // TODO: sync user cache, auto-assign task, ...
    }
}

