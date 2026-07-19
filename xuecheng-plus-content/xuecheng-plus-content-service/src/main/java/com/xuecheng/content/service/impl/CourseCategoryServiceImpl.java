package com.xuecheng.content.service.impl;

import com.xuecheng.content.mapper.CourseCategoryMapper;
import com.xuecheng.content.service.CourseCategoryService;
import com.xuecheng.model.dto.CourseCategoryTreeDTO;
import com.xuecheng.model.po.CourseCategory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CourseCategoryServiceImpl implements CourseCategoryService {
    @Resource
    private CourseCategoryMapper courseCategoryMapper;


    @Override
    public List<CourseCategoryTreeDTO> queryTreeNodes(String id) {

        List<CourseCategoryTreeDTO> courseCategoryTreeDTOS = courseCategoryMapper.selectTreeNodes(id);
        //先转换成Map集合方便查找父节点
        Map<String, CourseCategoryTreeDTO> mapTemp = courseCategoryTreeDTOS.stream().filter(item->!id.equals(item.getId())).collect(Collectors.toMap(CourseCategory::getId, value -> value));
        List<CourseCategoryTreeDTO> courseCategoryTreeDTOList = new ArrayList<>();
        //对每条数据进行遍历,进行分类
        courseCategoryTreeDTOS.stream().forEach(item->
                {
                    //如果父节点为空则传入根节点，相当于存了DTO的地址
                    if (item.getParentid().equals(id)){
                        courseCategoryTreeDTOList.add(item);
                    }
                    //如果不为空接入父节点作为子节点,这里采用了对象引用
                    CourseCategoryTreeDTO courseCategoryParent = mapTemp.get(item.getParentid());
                    if (courseCategoryParent.getChildrenTreeNodes() == null){
                        courseCategoryParent.setChildrenTreeNodes(new ArrayList<>());
                    }
                    courseCategoryParent.getChildrenTreeNodes().add(item);
                }
        );
        return courseCategoryTreeDTOList;
    }
}
