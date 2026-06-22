package org.example.springboot.dao;

import org.example.springboot.entity.Book;

import java.util.List;

/**
 * (Book)表数据库访问层
 *
 * @author makejava
 * @since 2026-06-17 23:23:53
 */
public interface BookDao {
    //查询所有图书
    List<Book> findAll();

    //根据ID查书
    Book findById(int id);

    //减库存
    int decreaseStock(int id);

    //加库存
    int increaseStock(int id);
}

