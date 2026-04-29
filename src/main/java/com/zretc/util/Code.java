package com.zretc.util;

//状态码
public class Code {
    public static final Integer SAVE_OK = 20011;
    public static final Integer DELETE_OK = 20021;
    public static final Integer UPDATE_OK = 20031;
    public static final Integer GET_OK = 20041;
    public static final Integer SAVE_ERR = 20010;
    public static final Integer DELETE_ERR = 20020;
    public static final Integer UPDATE_ERR = 20030;
    public static final Integer GET_ERR = 20040;

    // 异常处理相关状态码
    public static final Integer SYSTEM_ERR = 50001; // 系统异常
    public static final Integer SYSTEM_TIMEOUT_ERR = 50002; // 系统超时
    public static final Integer SYSTEM_UNKNOW_ERR = 59999; // 系统不知道的错误
    public static final Integer BUSINESS_ERR = 60002; // 业务异常
}
