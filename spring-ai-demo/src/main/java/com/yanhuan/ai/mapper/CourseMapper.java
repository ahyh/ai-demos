package com.yanhuan.ai.mapper;

import com.yanhuan.ai.pojo.Course;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CourseMapper {

    Course getCourseById(Long id);

    boolean insert(Course chatSession);

    boolean deleteById(Long id);
}
