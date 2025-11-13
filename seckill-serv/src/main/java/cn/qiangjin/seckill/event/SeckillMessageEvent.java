package cn.qiangjin.seckill.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Value;

import java.time.Instant;
import java.util.Date;

/**
 * 秒杀消息事件
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class SeckillMessageEvent extends BaseEvent<SeckillMessageEvent.SeckillMessage> {

    @Value("${kafka.topic.user}")
    private String topic;

    @Override
    public EventMessage<SeckillMessage> buildEventMessage(SeckillMessage data) {
        return EventMessage.<SeckillMessage>builder()
                .id(RandomStringUtils.randomNumeric(11))
                .timestamp(Instant.now())
                .data(data)
                .build();
    }

    @Override
    public String topic() {
        return topic;
    }

    /**
     * 把要推送的事件消息聚合到当前类下
     *
     * <p> 事件消息的发送，消息体的定义，聚合到一个类中来实现。可以让代码更加整洁。
     */
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class SeckillMessage {
        private String userId;
        private Long productId;
        /** 购买数量 */
        private Integer amount;
        private String requestId;
    }
}
