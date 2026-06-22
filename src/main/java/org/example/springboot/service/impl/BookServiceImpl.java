package org.example.springboot.service.impl;

import com.alibaba.fastjson.JSON;
import org.example.springboot.entity.Book;
import org.example.springboot.dao.BookDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.example.springboot.service.BookService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * (Book)表服务实现类
 *
 * @author makejava
 * @since 2026-06-17 23:23:55
 */
@Service("bookService")
public class BookServiceImpl implements BookService {
    @Resource
    private BookDao bookDao;

    @Autowired
    private StringRedisTemplate redisTemplate;

    //查询所有图书
    @Override
    public List<Book> findAll() {
        return bookDao.findAll();
    }

    //根据id查书
    @Override
    public Book findById(int id) {
        //查询redis
        String key = "book" + id;
        String json = redisTemplate.opsForValue().get(key);
        if (json != null) {
            return JSON.parseObject(json, Book.class);
        }
        //查数据库
        Book book = bookDao.findById(id);
        if(book != null) {
            redisTemplate.opsForValue().set(key, JSON.toJSONString(book),10, TimeUnit.MINUTES);
        }
        return book;
    }
}
