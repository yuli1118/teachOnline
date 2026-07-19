package com.xuecheng.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class EditCourseDTO extends AddCourseDTO {
    @ApiModelProperty(value = "课程id",
            required = true)
    private Long id;
}
