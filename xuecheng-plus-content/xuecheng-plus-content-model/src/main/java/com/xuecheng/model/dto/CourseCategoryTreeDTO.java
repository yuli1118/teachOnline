package com.xuecheng.model.dto;

import com.xuecheng.model.po.CourseCategory;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class CourseCategoryTreeDTO extends CourseCategory implements Serializable {
    private List<CourseCategoryTreeDTO> childrenTreeNodes;
}
