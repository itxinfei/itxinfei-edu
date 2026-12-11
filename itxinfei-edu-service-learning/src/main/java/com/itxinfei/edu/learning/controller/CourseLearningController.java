package com.itxinfei.edu.learning.controller;

import com.itxinfei.edu.api.learning.CourseLearningControllerApi;
import com.itxinfei.edu.framework.domain.learning.respones.GetMediaResult;
import com.itxinfei.edu.learning.service.LearningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 */
@RestController
@RequestMapping("/learning/course")
public class CourseLearningController implements CourseLearningControllerApi {

    @Autowired
    LearningService learningService;

    /**
     * root
     * @param courseId
     * @param teachplanId
     * @return
     */
    @Override
    @GetMapping("/getmedia/{courseId}/{teachplanId}")
    public GetMediaResult getmedia(@PathVariable("courseId") String courseId
            ,@PathVariable("teachplanId") String teachplanId) {
        return learningService.getmedia(courseId,teachplanId);
    }
}
