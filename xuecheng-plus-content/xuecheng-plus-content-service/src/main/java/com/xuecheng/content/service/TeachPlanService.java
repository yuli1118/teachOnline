package com.xuecheng.content.service;

import com.xuecheng.model.dto.SaveTeachPlanDTO;
import com.xuecheng.model.dto.TeachPlanDTO;

import java.util.List;

public interface TeachPlanService {
    List<TeachPlanDTO> findTeachPlanTree(Long courseId);

    /**
     * 新增或修改或保存课程计划
     * @param saveTeachPlanDTO
     */
    void saveTeachPlan(SaveTeachPlanDTO saveTeachPlanDTO);
}
