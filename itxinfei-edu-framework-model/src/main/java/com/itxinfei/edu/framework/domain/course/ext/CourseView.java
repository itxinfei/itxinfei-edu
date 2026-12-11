package com.itxinfei.edu.framework.domain.course.ext;

import com.itxinfei.edu.framework.domain.course.CourseBase;
import com.itxinfei.edu.framework.domain.course.CourseMarket;
import com.itxinfei.edu.framework.domain.course.CoursePic;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * @author Administrator
 * @version 1.0
 **/
@Data
@NoArgsConstructor
@ToString
public class CourseView implements java.io.Serializable {
    private CourseBase courseBase;
    private CoursePic coursePic;
    private CourseMarket courseMarket;
    private TeachplanNode teachplanNode;
}
