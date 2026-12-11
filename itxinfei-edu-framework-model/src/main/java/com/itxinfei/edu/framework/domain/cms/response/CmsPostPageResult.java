package com.itxinfei.edu.framework.domain.cms.response;

import com.itxinfei.edu.framework.model.response.ResponseResult;
import com.itxinfei.edu.framework.model.response.ResultCode;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CmsPostPageResult extends ResponseResult {

    String pageUrl;

    public CmsPostPageResult(ResultCode resultCode, String pageUrl) {
        super(resultCode);
        this.pageUrl = pageUrl;
    }
}
