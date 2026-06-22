package org.example.springboot.dao;

import org.example.springboot.entity.BorrowRecord;

import java.util.List;

/**
 * (BorrowRecord)表数据库访问层
 *
 * @author makejava
 * @since 2026-06-17 23:24:31
 */
public interface BorrowRecordDao {
    //检查是否已借阅
    int exists(int userId,int bookId,int status);

    //新建借阅记录
    int addRecord(BorrowRecord record);

    //根据ID查询借阅记录
    BorrowRecord findById(int id);

    //根据用户和图书查询借阅记录
    BorrowRecord findByUserIdAndBookId(int userId,int bookId);

    //查询用户的借阅列表
    List<BorrowRecord> findByUserId(int userId);

    //更新归还状态
    int updateReturn(int id);

}

