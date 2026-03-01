package com.zhiguang.search.controller;

import com.zhiguang.search.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping("/query")
    public Map<String, Object> search(@RequestParam String keyword, 
                                     @RequestParam(required = false, defaultValue = "1") int page, 
                                     @RequestParam(required = false, defaultValue = "10") int size) {
        return searchService.search(keyword, page, size);
    }
}
