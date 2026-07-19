package com.xuecheng.content.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xuecheng.content.mapper.TeachplanMapper;
import com.xuecheng.content.service.TeachPlanService;
import com.xuecheng.model.dto.SaveTeachPlanDTO;
import com.xuecheng.model.dto.TeachPlanDTO;
import com.xuecheng.model.po.Teachplan;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
@Service
public class TeachPlanServiceImpl implements TeachPlanService {

    @Resource
    private TeachplanMapper teachplanMapper;
    @Override
    public List<TeachPlanDTO> findTeachPlanTree(Long courseId) {
        return teachplanMapper.selectTreeNodes(courseId);
    }

    @Override
    public void saveTeachPlan(SaveTeachPlanDTO saveTeachPlanDTO) {
        Long teachPlanId = saveTeachPlanDTO.getId();
        // 通过有无课程id判断是否修改
        if( teachPlanId == null){
            //新增
            Teachplan teachPlan = new Teachplan();
            BeanUtils.copyProperties(saveTeachPlanDTO,teachPlan);
            //确定排序字段，找到它的同级节点个数，排序字段就是个数加一，select count(*) from teachplan where courseId = #{courseId} parentid = #{parentid}
            Long courseId = saveTeachPlanDTO.getCourseId();
            Long parentId = saveTeachPlanDTO.getParentid();
            LambdaQueryWrapper<Teachplan> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(Teachplan::getCourseId, courseId).eq(Teachplan::getParentid, parentId);
            Integer count = teachplanMapper.selectCount(queryWrapper);
            teachPlan.setOrderby(count+1);
            teachplanMapper.insert(teachPlan);
        }else{
            // 修改
            Teachplan teachplan = teachplanMapper.selectById(teachPlanId);
            BeanUtils.copyProperties(saveTeachPlanDTO,teachplan);
            teachplanMapper.updateById(teachplan);
        }
    }
}
