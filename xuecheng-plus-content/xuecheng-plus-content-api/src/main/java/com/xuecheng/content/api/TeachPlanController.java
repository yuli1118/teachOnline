package com.xuecheng.content.api;

import com.xuecheng.content.service.TeachPlanService;
import com.xuecheng.model.dto.BindTeachplanMediaDto;
import com.xuecheng.model.dto.SaveTeachPlanDTO;
import com.xuecheng.model.dto.TeachPlanDTO;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
public class TeachPlanController {

    @Resource
    private TeachPlanService teachPlanService;

    // 查询课程计划
    @ApiOperation("查询课程计划树形结构")
    @GetMapping("/teachplan/{courseId}/tree-nodes")
    public List<TeachPlanDTO> getTreeNodes(@PathVariable Long courseId){
        return teachPlanService.findTeachPlanTree(courseId);
    }

    @ApiOperation("课程计划创建或修改")
    @PostMapping("/teachplan")
    public void saveTeachPlan(@RequestBody SaveTeachPlanDTO saveTeachPlanDTO){
        teachPlanService.saveTeachPlan(saveTeachPlanDTO);
    }
    
    @ApiOperation("课程计划和媒资关联")
    @PostMapping("/teachplan/association/media")
    public void associationMedia(@RequestBody BindTeachplanMediaDto bindTeachplanMediaDto){

    }
}
