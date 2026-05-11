package com.yanhuan.ai.controller;

import com.yanhuan.ai.pojo.Course;
import com.yanhuan.ai.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RequestMapping("/course")
@RestController
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public Map<String, Object> insertCourse(@RequestBody Course course) {
        Map<String, Object> map = new HashMap<>();
        map.put("result",  courseService.insert(course));
        return map;
    }
}
