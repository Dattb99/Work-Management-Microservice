//package com.bkacad.thuchanh.service_quanly_nguoidung.messaging;
//
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//import java.util.Map;
//
//@Service
//public class TaskEventListener {
//
//    @RabbitListener(queues = com.bkacad.thuchanh.service_quanly_nguoidung.config.RabbitConfig.QUEUE_TASK_EVENTS_FOR_USER)
//    public void onTaskCreated(Map<String, Object> payload) {
//        System.out.println("[UserService] nhận task.created: " + payload);
//        // TODO: cập nhật thống kê, gửi noti, ...
//    }
//}
//
