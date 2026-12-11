package com.itxinfei.edu.manage_course.dao;

import com.itxinfei.edu.framework.domain.course.ext.TeachplanNode;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TeachplanMapper {
    public TeachplanNode selectList(String courseId);
}
