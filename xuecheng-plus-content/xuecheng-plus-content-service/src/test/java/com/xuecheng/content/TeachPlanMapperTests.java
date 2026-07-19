package com.xuecheng.content;

import com.xuecheng.content.mapper.TeachplanMapper;
import com.xuecheng.model.dto.TeachPlanDTO;
import com.xuecheng.model.po.Teachplan;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.List;

@SpringBootTest
public class TeachPlanMapperTests {
    @Resource
    TeachplanMapper teachplanMapper;
    @Test
    public void selectTreeNodes() {
        List<TeachPlanDTO> teachplans = teachplanMapper.selectTreeNodes(117L);
        System.out.println(teachplans);
    }

}
