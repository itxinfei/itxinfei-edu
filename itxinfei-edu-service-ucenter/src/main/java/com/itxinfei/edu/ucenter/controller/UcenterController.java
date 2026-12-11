package com.itxinfei.edu.ucenter.controller;

import com.itxinfei.edu.api.ucenter.UcenterControllerApi;
import com.itxinfei.edu.framework.domain.ucenter.ext.XcUserExt;
import com.itxinfei.edu.ucenter.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *
 */
@RestController
@RequestMapping("/ucenter")
public class UcenterController implements UcenterControllerApi {

    @Resource
    UserService userService;

    /**
     * 查询用户
     *
     * @param username
     * @return
     */
    @Override
    @GetMapping("/getuserext")
    public XcUserExt getUserext(@RequestParam("username") String username) {
        return userService.getUserExt(username);
    }
}
