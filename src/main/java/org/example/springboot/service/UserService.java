package org.example.springboot.service;

/**
 * (User)表服务接口
 *
 * @author makejava
 * @since 2026-06-17 23:24:44
 */
public interface UserService {
    //登录
    String login(String username, String password);

    //注册
    void register(String username, String password);
}
