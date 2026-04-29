package com.zretc.controller;

import com.zretc.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class LoginController {
    @Autowired//持有服务层
    private LoginService loginService;

    @PostMapping("/login")
    public boolean login(@RequestParam(value = "password", defaultValue = "") String password) {
            return loginService.login(password);
    }
}
