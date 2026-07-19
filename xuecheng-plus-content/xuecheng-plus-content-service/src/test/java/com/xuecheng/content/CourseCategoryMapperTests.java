package com.xuecheng.content;

import com.xuecheng.content.mapper.CourseCategoryMapper;
import com.xuecheng.model.dto.CourseCategoryTreeDTO;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.List;

@SpringBootTest
public class CourseCategoryMapperTests {
    @Resource
    CourseCategoryMapper courseCategoryMapper;
    @Test
    void testCourseCategoryMapper(){
        List<CourseCategoryTreeDTO> courseCategoryTreeDTOS = courseCategoryMapper.selectTreeNodes("1");
        System.out.println(courseCategoryTreeDTOS);
    }
}
