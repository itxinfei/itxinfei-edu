package com.itxinfei.edu.api.ucenter;

import com.itxinfei.edu.framework.domain.ucenter.ext.XcUserExt;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 根据账号查询用户信息
 */
@Api(value = "用户中心", description = "用户中心管理")
public interface UcenterControllerApi {

    @ApiOperation("根据用户账号查询用户信息")
    public XcUserExt getUserext(String username);
}
