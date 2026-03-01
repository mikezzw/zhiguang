package com.zhiguang.content.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhiguang.content.entity.Content;
import com.zhiguang.content.mapper.ContentMapper;
import com.zhiguang.content.service.ContentService;
import org.springframework.stereotype.Service;

@Service
public class ContentServiceImpl extends ServiceImpl<ContentMapper, Content> implements ContentService {
}
