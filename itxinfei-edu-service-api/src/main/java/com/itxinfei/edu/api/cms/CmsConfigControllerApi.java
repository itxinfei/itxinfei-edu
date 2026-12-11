package com.itxinfei.edu.api.cms;

import com.itxinfei.edu.framework.domain.cms.CmsPage;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Api(value = "cms配置管理接口", description = "cms配置管理接口，提供数据模型的管理、查询接口")
public interface CmsConfigControllerApi {

    @ApiOperation("根据id查询CMS配置信息")
    CmsPage getmodel(String id);

}
