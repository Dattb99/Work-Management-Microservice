package com.bkacad.thuchanh.service_quanly_congviec.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "app.events";
    public static final String RK_USER_CREATED = "user.created";
    public static final String RK_TASK_CREATED = "task.created";

    public static final String QUEUE_USER_EVENTS_FOR_TASK = "q.user.created.for.task";
    public static final String QUEUE_TASK_EVENTS_FOR_USER = "q.task.created.for.user";

    @Bean
    TopicExchange appExchange() {
        return new TopicExchange(EXCHANGE, true, false); }

    @Bean
    Queue qUserEventsForTask() {
        return new Queue(QUEUE_USER_EVENTS_FOR_TASK, true); }

    // Congviec service chỉ cần listen user.created
    @Bean
    Binding bindUserEventsForTask(Queue qUserEventsForTask, TopicExchange appExchange) {
        return BindingBuilder.bind(qUserEventsForTask).to(appExchange).with(RK_USER_CREATED);
    }
}

