package com.itxinfei.edu.api.auth;

import com.itxinfei.edu.framework.domain.ucenter.request.LoginRequest;
import com.itxinfei.edu.framework.domain.ucenter.response.JwtResult;
import com.itxinfei.edu.framework.domain.ucenter.response.LoginResult;
import com.itxinfei.edu.framework.model.response.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Api(value = "用户认证", description = "用户认证接口")
public interface AuthControllerApi {

    @ApiOperation("登录")
    LoginResult login(LoginRequest loginRequest);

    @ApiOperation("退出")
    ResponseResult logout();

    @ApiOperation("查询用户jwt令牌")
    JwtResult userjwt();
}
