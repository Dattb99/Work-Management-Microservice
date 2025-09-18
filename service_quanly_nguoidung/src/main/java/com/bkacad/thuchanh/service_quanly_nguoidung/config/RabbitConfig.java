//package com.bkacad.thuchanh.service_quanly_nguoidung.config;
//
//import org.springframework.amqp.core.Binding;
//import org.springframework.amqp.core.BindingBuilder;
//import org.springframework.amqp.core.Queue;
//import org.springframework.amqp.core.TopicExchange;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class RabbitConfig {
//    public static final String EXCHANGE = "app.events";
//    public static final String RK_USER_CREATED = "user.created";
//    public static final String RK_TASK_CREATED = "task.created";
//
//    public static final String QUEUE_USER_EVENTS_FOR_TASK = "q.user.created.for.task";
//    public static final String QUEUE_TASK_EVENTS_FOR_USER = "q.task.created.for.user";
//
//    @Bean
//    TopicExchange appExchange() {
//        return new TopicExchange(EXCHANGE, true, false); }
//
//    @Bean
//    Queue qTaskEventsForUser() {
//        return new Queue(QUEUE_TASK_EVENTS_FOR_USER, true); }
//
//    // Nguoidung service chỉ cần listen task.created
//    @Bean
//    Binding bindTaskEventsForUser(Queue qTaskEventsForUser, TopicExchange appExchange) {
//        return BindingBuilder.bind(qTaskEventsForUser).to(appExchange).with(RK_TASK_CREATED);
//    }
//}
