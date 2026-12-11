package com.itxinfei.edu.framework.exception;

import com.itxinfei.edu.framework.model.response.ResultCode;

/**
 * 异常抛出类
 **/
public class ExceptionCast {
    /**
     * 使用此静态方法抛出自定义异常
     *
     * @param resultCode
     */
    public static void cast(ResultCode resultCode) {
        throw new CustomException(resultCode);
    }
}
