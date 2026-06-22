package org.example.springboot.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.io.Serializable;

/**
 * (BorrowRecord)实体类
 *
 * @author makejava
 * @since 2026-06-17 23:24:31
 */
@Data
public class BorrowRecord implements Serializable {
    private int id;
    private int userId;
    private int bookId;
    private int status;
    private LocalDateTime borrowTime;
    private LocalDateTime returnTime;
}

