package org.example.springboot.listener;


import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.example.springboot.mq.BorrowMessage;
import org.springframework.stereotype.Component;

@Component
//配置MQ监听，主题和消费者组名
@RocketMQMessageListener(topic = "borrow-topic",consumerGroup = "borrow-consumer-group")
public class BorrowMessageListener implements RocketMQListener<BorrowMessage> {

    @Override
    public void onMessage(BorrowMessage borrowMessage) {
        System.out.println("收到借书消息："+borrowMessage);
    }
}
