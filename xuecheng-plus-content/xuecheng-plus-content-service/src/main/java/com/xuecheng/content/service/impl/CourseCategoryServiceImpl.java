package com.xuecheng.content.service.impl;

import com.xuecheng.content.mapper.CourseCategoryMapper;
import com.xuecheng.content.service.CourseCategoryService;
import com.xuecheng.model.dto.CourseCategoryTreeDto;
import com.xuecheng.model.po.CourseCategory;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CourseCategoryServiceImpl implements CourseCategoryService {
    @Resource
    private CourseCategoryMapper courseCategoryMapper;


    @Override
    public List<CourseCategoryTreeDto> queryTreeNodes(String id) {

        List<CourseCategoryTreeDto> courseCategoryTreeDtos = courseCategoryMapper.selectTreeNodes(id);
        //先转换成Map集合方便查找父节点
        Map<String, CourseCategoryTreeDto> mapTemp = courseCategoryTreeDtos.stream().filter(item->!id.equals(item.getId())).collect(Collectors.toMap(CourseCategory::getId, value -> value));
        List<CourseCategoryTreeDto> courseCategoryTreeDtoList = new ArrayList<>();
        //对每条数据进行遍历,进行分类
        courseCategoryTreeDtos.stream().forEach(item->
                {
                    //如果父节点为空则传入根节点，相当于存了DTO的地址
                    if (item.getParentid().equals(id)){
                        courseCategoryTreeDtoList.add(item);
                    }
                    //如果不为空接入父节点作为子节点,这里采用了对象引用
                    CourseCategoryTreeDto courseCategoryParent = mapTemp.get(item.getParentid());
                    if (courseCategoryParent.getChildrenTreeNodes() == null){
                        courseCategoryParent.setChildrenTreeNodes(new ArrayList<>());
                    }
                    courseCategoryParent.getChildrenTreeNodes().add(item);
                }
        );
        return courseCategoryTreeDtoList;
    }
}
