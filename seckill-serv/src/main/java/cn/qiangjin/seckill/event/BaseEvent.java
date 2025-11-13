package cn.qiangjin.seckill.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Date;

/**
 * 消息的基类，每一个要发送的消息都遵守这个结构
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Data
public abstract class BaseEvent<T> {

    public abstract EventMessage<T> buildEventMessage(T data);

    public abstract String topic();

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class EventMessage<T> {
        private String id;
        private Instant timestamp;
        private T data;
    }
}
