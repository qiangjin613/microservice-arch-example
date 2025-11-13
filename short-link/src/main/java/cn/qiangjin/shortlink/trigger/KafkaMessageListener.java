package cn.qiangjin.shortlink.trigger;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * 接收消息（在触发器层监听消息，来完成解耦的业务流程）
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@Component
public class KafkaMessageListener {

//    @KafkaListener(topics = "${kafka.topic.user}", groupId = "${kafka.topic.group}", concurrency = "1")
    public void topicTest(ConsumerRecord<?, ?> record, Acknowledgment ack, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        Optional<?> message = Optional.ofNullable(record.value());
        if (message.isPresent()) {
            Object msg = message.get();
            try {
                // 接收到消息后的逻辑处理
                // 应该在执行完所有消费业务逻辑之后，再发送消费确认。
                // 从而避免消息丢失


                // 确认消息完成，手动管理 ACK，当抛出异常时，消息会进行重试
                // （也是 Kafka 中的：手动确认 offset）
                ack.acknowledge();
                log.info("Kafka消费成功! Topic:" + topic + ",Message:" + msg);
            } catch (Exception e) {
                e.printStackTrace();
                log.error("Kafka消费失败！Topic:" + topic + ",Message:" + msg, e);
            }
        }
    }
}
