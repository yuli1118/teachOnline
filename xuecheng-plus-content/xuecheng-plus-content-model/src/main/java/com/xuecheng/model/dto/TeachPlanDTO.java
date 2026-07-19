package com.xuecheng.model.dto;

import com.xuecheng.model.po.Teachplan;
import com.xuecheng.model.po.TeachplanMedia;
import lombok.Data;

import java.util.List;

/**
 * 课程计划模型类
 */
@Data
public class TeachPlanDTO extends Teachplan {
    // 课程计划媒资信息
    private TeachplanMedia teachplanMedia;

    // 课程计划树形结构(小章节)
    List<TeachPlanDTO> teachPlanTreeNodes;
}
