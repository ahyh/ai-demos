package com.yanhuan.ai.tools;

import com.yanhuan.ai.pojo.Course;
import com.yanhuan.ai.service.CourseService;
import com.yanhuan.ai.tools.result.CourseInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Tools Calling
 */
@Component
@RequiredArgsConstructor
public class CourseTools {

    private final CourseService courseService;

    /**
     * 模拟一个courseInfo
     */
    @Tool(description = ToolsConstants.Tools.QUERY_COURSE_BY_ID)
    public CourseInfo queryCourseById(
            @ToolParam(description = ToolsConstants.ToolParams.COURSE_ID) Long courseId,
            ToolContext toolContext    // tool context
    ) {
        Course course = courseService.getCourseById(courseId);
        CourseInfo courseInfo = new CourseInfo();
        courseInfo.setId(course.getId());
        courseInfo.setName(course.getCourseName());

        String requestId = String.valueOf(toolContext.getContext().get("requestId"));
        String fieldId = "course_" + courseId;
        ToolResultHolder.put(requestId, fieldId, courseInfo);

        return courseInfo;
    }
}
