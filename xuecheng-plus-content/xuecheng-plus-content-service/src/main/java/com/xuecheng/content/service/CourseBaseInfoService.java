package com.xuecheng.content.service;

import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.model.dto.AddCourseDTO;
import com.xuecheng.model.dto.CourseBaseInfoDTO;
import com.xuecheng.model.dto.EditCourseDTO;
import com.xuecheng.model.dto.QueryCourseParamsDTO;
import com.xuecheng.model.po.CourseBase;

public interface CourseBaseInfoService{

    /**
     * 课程查询接口
     * @param pageParams 分页参数
     * @param queryCourseParamsDto 查询条件
     * @return
     */
    PageResult<CourseBase> queryCourseBaseList(PageParams pageParams, QueryCourseParamsDTO queryCourseParamsDto);

    /**
     * 新增课程
     * @param companyId 机构id
     * @param addCourseDto 课程信息
     * @return
     */
    CourseBaseInfoDTO createCourseBase(Long companyId, AddCourseDTO addCourseDto);

    /**
     * 根据课程id查询课程信息
     * @param courseId 课程id
     * @return
     */
    CourseBaseInfoDTO getCourseBaseInfo(Long courseId);


    /**
     * 修改课程信息
     * @param companyId 机构id
     * @param editCourseDTO 课程信息
     * @return
     */
    CourseBaseInfoDTO updateCourseBase(long companyId, EditCourseDTO editCourseDTO);
}
