package org.example.springboot.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.example.springboot.service.UserService;
import org.springframework.web.bind.annotation.*;

/**
 * (User)表控制层
 *
 * @author makejava
 * @since 2026-06-17 23:24:44
 */
@RestController
@RequestMapping("user")
public class UserController {
    @Autowired
    private UserService userService;

    //登录
    @RequestMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        return userService.login(username,password);
    }

    //注册
    @RequestMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password) {
        userService.register(username,password);
        return "注册成功！";
    }
}

