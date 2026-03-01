package com.zhiguang.content.controller;

import com.zhiguang.content.entity.Content;
import com.zhiguang.content.service.ContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/content")
public class ContentController {

    @Autowired
    private ContentService contentService;

    @PostMapping("/create")
    public Map<String, Object> create(@RequestBody Content content) {
        boolean result = contentService.save(content);
        return Map.of("success", result);
    }

    @GetMapping("/list")
    public List<Content> list() {
        return contentService.list();
    }

    @GetMapping("/get/{id}")
    public Content getById(@PathVariable Long id) {
        return contentService.getById(id);
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Content content) {
        boolean result = contentService.updateById(content);
        return Map.of("success", result);
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        boolean result = contentService.removeById(id);
        return Map.of("success", result);
    }
}
