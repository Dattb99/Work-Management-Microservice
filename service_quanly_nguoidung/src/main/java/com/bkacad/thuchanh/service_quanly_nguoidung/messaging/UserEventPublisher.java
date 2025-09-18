//package com.bkacad.thuchanh.service_quanly_nguoidung.messaging;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.stereotype.Service;
//
//import java.util.Map;
//
//@Service
//@RequiredArgsConstructor
//public class UserEventPublisher {
//    private final RabbitTemplate rabbitTemplate;
//
//    public void publishUserCreated(Long userId, String username) {
//        Map<String, Object> payload = Map.of("userId", userId, "username", username, "event", "USER_CREATED");
//        rabbitTemplate.convertAndSend(
//                com.bkacad.thuchanh.service_quanly_nguoidung.config.RabbitConfig.EXCHANGE,
//                com.bkacad.thuchanh.service_quanly_nguoidung.config.RabbitConfig.RK_USER_CREATED,
//                payload
//        );
//    }
//}
//
