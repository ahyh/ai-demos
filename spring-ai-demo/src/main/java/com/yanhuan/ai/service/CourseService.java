package com.yanhuan.ai.service;

import com.yanhuan.ai.pojo.Course;

public interface CourseService {

    Course getCourseById(Long id);

    boolean insert(Course chatSession);

    boolean deleteById(Long id);
}
