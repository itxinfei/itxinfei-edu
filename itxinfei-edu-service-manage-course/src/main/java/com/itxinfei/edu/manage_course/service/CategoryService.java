package com.itxinfei.edu.manage_course.service;

import com.itxinfei.edu.framework.domain.course.ext.CategoryNode;
import com.itxinfei.edu.manage_course.dao.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@SuppressWarnings("ALL")
@Service
public class CategoryService {

    @Autowired
    CategoryMapper categoryMapper;
    //查询分类
    public CategoryNode findList(){
        return categoryMapper.selectList();
    }
}
