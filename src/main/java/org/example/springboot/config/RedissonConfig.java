package org.example.springboot.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedissonConfig {
    //读取redis地址
    @Value("${spring.redis.host}")
    private String host;
    //读取redis端口
    @Value("${spring.redis.port}")
    private int port;

    @Bean
    public RedissonClient redisson() {
        //创建Redisson配置对象
        Config config = new Config();
        config.useSingleServer()    //单机模式
                .setAddress("redis://" + host + ":" + port);    //设置连接地址
        return Redisson.create(config);
    }
}
