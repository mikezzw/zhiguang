package com.zhiguang.ai.service;

import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AiSummaryService {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    public Map<String, Object> generateSummary(String content) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            String prompt = "请对以下内容进行摘要，要求简洁明了，抓住核心要点：\n" + content;
            
            OpenAiChatOptions options = OpenAiChatOptions.builder()
                    .withModel("gpt-3.5-turbo")
                    .withTemperature(0.7)
                    .withMaxTokens(200)
                    .build();
            
            String summary = openAiChatModel.call(prompt, options);
            
            result.put("success", true);
            result.put("summary", summary);
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        
        return result;
    }
}
