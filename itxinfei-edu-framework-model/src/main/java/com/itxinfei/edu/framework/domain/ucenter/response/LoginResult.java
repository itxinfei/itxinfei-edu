package com.itxinfei.edu.framework.domain.ucenter.response;

import com.itxinfei.edu.framework.model.response.ResponseResult;
import com.itxinfei.edu.framework.model.response.ResultCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@ToString
@NoArgsConstructor
public class LoginResult extends ResponseResult {
    public LoginResult(ResultCode resultCode,String token) {
        super(resultCode);
        this.token = token;
    }
    private String token;
}
