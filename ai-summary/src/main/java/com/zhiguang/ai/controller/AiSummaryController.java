package com.zhiguang.ai.controller;

import com.zhiguang.ai.service.AiSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/summary")
public class AiSummaryController {

    @Autowired
    private AiSummaryService aiSummaryService;

    @PostMapping("/generate")
    public Map<String, Object> generateSummary(@RequestBody Map<String, String> request) {
        String content = request.get("content");
        return aiSummaryService.generateSummary(content);
    }
}
