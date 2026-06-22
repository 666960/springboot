package org.example.springboot.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.example.springboot.config.RedissonConfig;
import org.example.springboot.dao.BookDao;
import org.example.springboot.entity.Book;
import org.example.springboot.entity.BorrowRecord;
import org.example.springboot.dao.BorrowRecordDao;
import org.example.springboot.mq.BorrowMessage;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.example.springboot.service.BorrowRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

/**
 * (BorrowRecord)表服务实现类
 *
 * @author makejava
 * @since 2026-06-17 23:24:31
 */
@Service("borrowRecordService")
public class BorrowRecordServiceImpl implements BorrowRecordService {
    @Resource
    private BorrowRecordDao borrowRecordDao;

    @Resource
    private BookDao bookDao;

    @Resource
    private RedissonClient redisson;

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    //借书
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void borrowBook(int userId, int bookId) {
        //创建锁对象
        String lockKey = "borrowLock:"+bookId;
        RLock lock = redisson.getLock(lockKey);
        try{
            //获取锁，最多等待三秒，锁持有10秒，超时自动释放，防止死锁
            boolean isLocked = lock.tryLock(3,10, TimeUnit.SECONDS);
            //获取锁失败，有人在借书
            if(!isLocked){
                throw new RuntimeException("请稍后再试");
            }

            //检查是否已借阅
            int count = borrowRecordDao.exists(userId,bookId,1);
            if(count > 0){
                throw new RuntimeException("您已借阅该书");
            }
            //检查图书
            Book book = bookDao.findById(bookId);
            if(book == null){
                throw new RuntimeException("该书不存在");
            }
            if(book.getStock()<=0){
                throw new RuntimeException("该书库存不足");
            }
            //有库存则减库存
            int decrease = bookDao.decreaseStock(bookId);
            if(decrease == 0){
                throw new RuntimeException("库存不足，借书失败");
            }
            //新建借阅记录
            BorrowRecord record = new BorrowRecord();
            record.setUserId(userId);
            record.setBookId(bookId);
            record.setStatus(1);
            record.setBorrowTime(LocalDateTime.now());
            borrowRecordDao.addRecord(record);

            //借书成功，发送MQ消息

            try {
                BorrowMessage message = new BorrowMessage(userId,bookId,"借书成功");
                String messageJson = objectMapper.writeValueAsString(message);
                rocketMQTemplate.convertAndSend("borrow-topic",messageJson);
            } catch (Exception e) {
                System.out.println("MQ发送失败："+e.getMessage());
            }


        }catch (InterruptedException e){
            throw new RuntimeException("获取锁失败");
        }finally{
            //无论成功失败都释放锁
            if(lock.isHeldByCurrentThread()){   //判断当前进行的锁情况
                lock.unlock();
            }
        }
    }

    //还书
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void returnBook(int userId, int bookId) {
        //查询借阅记录
        BorrowRecord record = borrowRecordDao.findByUserIdAndBookId(userId, bookId);
        if(record == null){
            throw new RuntimeException("未借阅该书");
        }
        borrowRecordDao.updateReturn(record.getId());
        //增加库存
        bookDao.increaseStock(bookId);

        //还书成功，发送MQ消息
        BorrowMessage message = new BorrowMessage(userId,bookId,"还书成功");
        rocketMQTemplate.convertAndSend("borrow-topic",message);
    }
}
