package com.xuecheng.content.api;

import com.xuecheng.base.exception.ValidationGroups;
import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.content.service.CourseBaseInfoService;
import com.xuecheng.model.dto.AddCourseDTO;
import com.xuecheng.model.dto.CourseBaseInfoDTO;
import com.xuecheng.model.dto.EditCourseDTO;
import com.xuecheng.model.dto.QueryCourseParamsDTO;
import com.xuecheng.model.po.CourseBase;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "课程信息管理接口")
@RestController
public class CourseBaseInfoController {

    @Resource
    private CourseBaseInfoService courseBaseInfoService;
    @ApiOperation("课程查询接口")
    @PostMapping("/course/list")
    public PageResult<CourseBase> list(PageParams pageParams, @RequestBody(required = false) QueryCourseParamsDTO queryCourseParamsDto){
        return courseBaseInfoService.queryCourseBaseList(pageParams,queryCourseParamsDto);
    }


    @ApiOperation("新增接口")
    @PostMapping("/content/course")
    public CourseBaseInfoDTO createCourseBase(@RequestBody @Validated(ValidationGroups.Insert.class) AddCourseDTO addCourseDto){
        return courseBaseInfoService.createCourseBase(123L,addCourseDto);
    }

    @ApiOperation("根据课程id查询接口")
    @PostMapping("/content/{courseId}")
    public CourseBaseInfoDTO getCourseBaseById(@PathVariable Long courseId){
        return courseBaseInfoService.getCourseBaseInfo(courseId);
    }

    @ApiOperation("修改接口")
    @PutMapping("/content")
    public CourseBaseInfoDTO modifyCourseBase(@RequestBody @Validated(ValidationGroups.Update.class)EditCourseDTO editCourseDTO){
        return courseBaseInfoService.updateCourseBase(123L,editCourseDTO);
    }

}
