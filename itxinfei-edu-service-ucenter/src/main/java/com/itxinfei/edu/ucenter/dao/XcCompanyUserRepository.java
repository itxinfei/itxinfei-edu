package com.itxinfei.edu.ucenter.dao;

import com.itxinfei.edu.framework.domain.ucenter.XcCompanyUser;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 */
@Mapper
public interface XcCompanyUserRepository extends JpaRepository<XcCompanyUser, String> {

    //根据用户id查询该用户所属的公司id
    XcCompanyUser findByUserId(String userId);
}
