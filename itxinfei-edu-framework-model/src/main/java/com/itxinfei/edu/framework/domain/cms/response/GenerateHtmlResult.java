package com.itxinfei.edu.framework.domain.cms.response;

import com.itxinfei.edu.framework.model.response.ResponseResult;
import com.itxinfei.edu.framework.model.response.ResultCode;
import lombok.Data;

@Data
public class GenerateHtmlResult extends ResponseResult {
    String html;

    public GenerateHtmlResult(ResultCode resultCode, String html) {
        super(resultCode);
        this.html = html;
    }
}
