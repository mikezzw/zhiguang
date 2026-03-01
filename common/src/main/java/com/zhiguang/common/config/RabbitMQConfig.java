package com.zhiguang.common.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // 交换机名称
    public static final String EXCHANGE_NAME = "zhiguang_exchange";

    // 队列名称
    public static final String QUEUE_SUMMARY = "zhiguang_summary_queue";

    // 路由键
    public static final String ROUTING_KEY_SUMMARY = "zhiguang.summary";

    // 创建交换机
    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    // 创建队列
    @Bean
    public Queue summaryQueue() {
        return new Queue(QUEUE_SUMMARY);
    }

    // 绑定队列和交换机
    @Bean
    public Binding summaryBinding(Queue summaryQueue, DirectExchange directExchange) {
        return BindingBuilder.bind(summaryQueue).to(directExchange).with(ROUTING_KEY_SUMMARY);
    }
}
