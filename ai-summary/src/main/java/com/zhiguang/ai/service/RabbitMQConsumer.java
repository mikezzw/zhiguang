package com.zhiguang.ai.service;

import com.zhiguang.common.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQConsumer {

    @Autowired
    private AiSummaryService aiSummaryService;

    @RabbitListener(queues = RabbitMQConfig.QUEUE_SUMMARY)
    public void processSummaryRequest(String content) {
        // 处理摘要请求
        aiSummaryService.generateSummary(content);
    }
}
