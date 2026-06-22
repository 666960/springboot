package org.example.springboot.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * (User)实体类
 *
 * @author makejava
 * @since 2026-06-17 23:24:44
 */
@Data
public class User implements Serializable {
    private int id;
    private String username;
    private String password;
}

