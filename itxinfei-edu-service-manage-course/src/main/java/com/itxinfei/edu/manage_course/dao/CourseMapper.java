package com.itxinfei.edu.manage_course.dao;

import com.github.pagehelper.Page;
import com.itxinfei.edu.framework.domain.course.CourseBase;
import com.itxinfei.edu.framework.domain.course.ext.CourseInfo;
import com.itxinfei.edu.framework.domain.course.request.CourseListRequest;
import org.apache.ibatis.annotations.Mapper;

/**
 * Created by Administrator.
 */
@Mapper
public interface CourseMapper {
   CourseBase findCourseBaseById(String id);

   Page<CourseInfo> findCourseListPage(CourseListRequest courseListRequest);
}
