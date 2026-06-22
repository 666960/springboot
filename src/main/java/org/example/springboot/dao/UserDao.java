package org.example.springboot.dao;

import org.example.springboot.entity.User;

/**
 * (User)表数据库访问层
 *
 * @author makejava
 * @since 2026-06-17 23:24:44
 */
public interface UserDao {
    //添加用户
    int addUser(User user);

    //查询
    User findUserByUsername(String username);
}

