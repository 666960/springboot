package org.example.springboot.service;

/**
 * (BorrowRecord)表服务接口
 *
 * @author makejava
 * @since 2026-06-17 23:24:31
 */
public interface BorrowRecordService {
    //借书
    void borrowBook(int userId, int bookId);

    //还书
    void returnBook(int userId, int bookId);
}
