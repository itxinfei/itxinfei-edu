package com.itxinfei.edu.ucenter.dao;

import com.itxinfei.edu.framework.domain.ucenter.XcUser;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 */
@Mapper
public interface XcUserRepository extends JpaRepository<XcUser,String> {

    //根据账号查询用户信息
    XcUser findByUsername(String username);
}
