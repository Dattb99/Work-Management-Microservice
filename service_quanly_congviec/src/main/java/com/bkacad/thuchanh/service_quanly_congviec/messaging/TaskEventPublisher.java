package com.bkacad.thuchanh.service_quanly_congviec.messaging;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class TaskEventPublisher {
    private final RabbitTemplate rabbitTemplate;

    public void publishTaskCreated(Long taskId, String title) {
        Map<String, Object> payload = Map.of("taskId", taskId, "title", title, "event", "TASK_CREATED");
        rabbitTemplate.convertAndSend(
                com.bkacad.thuchanh.service_quanly_congviec.config.RabbitConfig.EXCHANGE,
                com.bkacad.thuchanh.service_quanly_congviec.config.RabbitConfig.RK_TASK_CREATED,
                payload
        );
    }
}

