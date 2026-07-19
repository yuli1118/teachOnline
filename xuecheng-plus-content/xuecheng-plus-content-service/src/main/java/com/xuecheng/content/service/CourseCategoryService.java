package com.xuecheng.content.service;

import com.xuecheng.model.dto.CourseCategoryTreeDTO;

import java.util.List;

public interface CourseCategoryService {
    List<CourseCategoryTreeDTO> queryTreeNodes(String id);
}
