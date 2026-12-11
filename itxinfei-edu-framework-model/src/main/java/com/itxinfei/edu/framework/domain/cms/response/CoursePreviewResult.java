package com.itxinfei.edu.framework.domain.cms.response;

import com.itxinfei.edu.framework.model.response.ResponseResult;
import com.itxinfei.edu.framework.model.response.ResultCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@NoArgsConstructor
public class CoursePreviewResult extends ResponseResult {
    public CoursePreviewResult(ResultCode resultCode, String url) {
        super(resultCode);
        this.url = url;
    }
    String url;
}
