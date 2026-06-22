package org.example.springboot.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * (Book)实体类
 *
 * @author makejava
 * @since 2026-06-17 23:23:54
 */
@Data
public class Book implements Serializable {
    private int id;
    private String bookName;
    private String author;
    private int stock;
}

