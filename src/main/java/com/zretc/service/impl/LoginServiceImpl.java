package com.zretc.service.impl;

import com.zretc.dao.LoginReposity;
import com.zretc.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginReposity loginReposity;

    /**
     * 登录验证：输入密码，判断数据库中是否存在该密码
     * @param inputPassword 前端输入的密码
     * @return true=允许登录，false=密码不存在
     */
    public boolean login(String inputPassword) {
        // 直接调用自定义的existsByPassword方法，返回布尔值
        return loginReposity.existsByPassword(inputPassword);
    }

}
