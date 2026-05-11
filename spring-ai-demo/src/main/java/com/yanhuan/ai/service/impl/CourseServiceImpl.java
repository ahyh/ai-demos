package com.yanhuan.ai.service.impl;

import com.yanhuan.ai.mapper.CourseMapper;
import com.yanhuan.ai.pojo.Course;
import com.yanhuan.ai.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseMapper courseMapper;

    @Override
    public Course getCourseById(Long id) {
        return courseMapper.getCourseById(id);
    }

    @Override
    public boolean insert(Course course) {
        return courseMapper.insert(course);
    }

    @Override
    public boolean deleteById(Long id) {
        return courseMapper.deleteById(id);
    }
}
