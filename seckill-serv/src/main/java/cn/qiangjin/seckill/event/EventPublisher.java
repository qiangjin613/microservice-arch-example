package cn.qiangjin.seckill.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @SneakyThrows // 忽略 JSON 转换中的异常（shouldn't really happen）
    public void publish(String topic, BaseEvent.EventMessage<?> eventMessage) {
        try {
            String messageJson = objectMapper.writeValueAsString(eventMessage);
            kafkaTemplate.send(topic, messageJson);
            log.info("发送 MQ 消息 topic:{} message:{}", topic, messageJson);
        } catch (Exception e) {
            log.error("发送 MQ 消息失败 topic:{} message:{}", topic, objectMapper.writeValueAsString(eventMessage), e);
            throw e;
        }
    }
}
