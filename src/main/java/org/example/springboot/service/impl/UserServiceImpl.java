package org.example.springboot.service.impl;

import org.example.springboot.entity.User;
import org.example.springboot.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.example.springboot.service.UserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * (User)表服务实现类
 *
 * @author makejava
 * @since 2026-06-17 23:24:44
 */
@Service("userService")
public class UserServiceImpl implements UserService {
    @Resource
    private UserDao userDao;

    @Autowired
    private StringRedisTemplate redisTemplate;

    //登录
    @Override
    public String login(String username, String password) {
        User user = userDao.findUserByUsername(username);
        if(user == null){
            throw new RuntimeException("用户不存在");
        }
        if(!user.getPassword().equals(password)){
            throw new RuntimeException("密码错误");
        }
        //生成token存入redis
        String token = UUID.randomUUID().toString();
        redisTemplate.opsForValue().set("token:"+token, String.valueOf(user.getId()),30, TimeUnit.MINUTES);
        return token;
    }

    //注册
    @Override
    public void register(String username, String password) {
        User exist = userDao.findUserByUsername(username);
        if(exist != null){
            throw new RuntimeException("用户名已存在");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        userDao.addUser(user);
    }

}
