package com.itxinfei.edu.framework.domain.cms.response;

import com.itxinfei.edu.framework.domain.cms.CmsPage;
import com.itxinfei.edu.framework.model.response.ResponseResult;
import com.itxinfei.edu.framework.model.response.ResultCode;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CmsPageResult extends ResponseResult {
    CmsPage cmsPage;
    public CmsPageResult(ResultCode resultCode,CmsPage cmsPage) {
        super(resultCode);
        this.cmsPage = cmsPage;
    }
}
