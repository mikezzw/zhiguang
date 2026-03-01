package com.zhiguang.search.service;

import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.MatchQueryBuilder;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SearchService {

    @Autowired
    private RestHighLevelClient restHighLevelClient;

    public Map<String, Object> search(String keyword, int page, int size) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            SearchRequest searchRequest = new SearchRequest("zhiguang_content");
            SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
            
            // 构建查询
            MatchQueryBuilder matchQuery = new MatchQueryBuilder("content", keyword);
            sourceBuilder.query(matchQuery);
            
            // 配置高亮
            HighlightBuilder highlightBuilder = new HighlightBuilder();
            highlightBuilder.field("content");
            highlightBuilder.preTags("<em>");
            highlightBuilder.postTags("</em>");
            sourceBuilder.highlighter(highlightBuilder);
            
            // 分页
            sourceBuilder.from((page - 1) * size);
            sourceBuilder.size(size);
            
            searchRequest.source(sourceBuilder);
            
            SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
            
            // 处理结果
            List<Map<String, Object>> hits = new ArrayList<>();
            for (SearchHit hit : searchResponse.getHits().getHits()) {
                Map<String, Object> hitMap = hit.getSourceAsMap();
                // 添加高亮结果
                Map<String, HighlightField> highlightFields = hit.getHighlightFields();
                if (highlightFields.containsKey("content")) {
                    hitMap.put("highlighted_content", highlightFields.get("content").fragments()[0].toString());
                }
                hits.add(hitMap);
            }
            
            result.put("success", true);
            result.put("hits", hits);
            result.put("total", searchResponse.getHits().getTotalHits().value);
            result.put("page", page);
            result.put("size", size);
        } catch (IOException e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        
        return result;
    }
}
