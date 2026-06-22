package org.example.springboot.service;

import org.example.springboot.entity.Book;

import java.util.List;

/**
 * (Book)表服务接口
 *
 * @author makejava
 * @since 2026-06-17 23:23:55
 */
public interface BookService {
    //查询所有图书
    List<Book> findAll();

    //根据ID查书
    Book findById(int id);

}
