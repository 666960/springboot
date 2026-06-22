package org.example.springboot.mq;

import lombok.Data;

import java.io.Serializable;

@Data
public class BorrowMessage implements Serializable {
    private Integer userId;
    private Integer bookId;
    private String message;

    public BorrowMessage(){}

    public BorrowMessage(Integer userId, Integer bookId, String message) {
        this.userId = userId;
        this.bookId = bookId;
        this.message = message;
    }
}
