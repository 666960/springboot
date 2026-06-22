package org.example.springboot.controller;


import org.example.springboot.entity.Book;
import org.example.springboot.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * (Book)表控制层
 *
 * @author makejava
 * @since 2026-06-17 23:23:50
 */
@RestController
@RequestMapping("book")
public class BookController {
    @Autowired
    private BookService bookService;

    //查询所有的图书
    @RequestMapping("/list")
    public List<Book> list() {
        return bookService.findAll();
    }

    //根据ID查询
    @RequestMapping("/{id}")
    public Book findById(@PathVariable int id) {
        return bookService.findById(id);
    }
}

