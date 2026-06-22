package org.example.springboot.controller;

import org.example.springboot.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * (BorrowRecord)表控制层
 *
 * @author makejava
 * @since 2026-06-17 23:24:31
 */
@RestController
@RequestMapping("borrowRecord")
public class BorrowRecordController {
    @Autowired
    private BorrowRecordService borrowRecordService;

    //借书
    @RequestMapping("/borrow")
    public String borrow(@RequestParam int userId,@RequestParam int bookId){
        borrowRecordService.borrowBook(userId,bookId);
        return "借书成功";
    }

    //还书
    @RequestMapping("/return")
    public String returnBook(@RequestParam int userId,@RequestParam int bookId){
        borrowRecordService.returnBook(userId,bookId);
        return "还书成功";
    }
}

