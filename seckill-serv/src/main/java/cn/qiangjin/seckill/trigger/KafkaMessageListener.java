package cn.qiangjin.seckill.trigger;

import cn.qiangjin.seckill.event.BaseEvent;
import cn.qiangjin.seckill.event.SeckillMessageEvent;
import cn.qiangjin.seckill.service.SeckillService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

/**
 * 接收消息（在触发器层监听消息，来完成解耦的业务流程）
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaMessageListener {

    private final SeckillService seckillService;

    /**
     * 消费秒杀任务
     */
    @KafkaListener(topics = "${kafka.topic.user}", groupId = "${kafka.topic.group}", concurrency = "1")
    public void consumeSeckillEvent(ConsumerRecord<String, BaseEvent.EventMessage<SeckillMessageEvent.SeckillMessage>> record, Acknowledgment ack, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        Optional<BaseEvent.EventMessage<SeckillMessageEvent.SeckillMessage>> msg = Optional.ofNullable(record.value());
        if (msg.isPresent()) {
            BaseEvent.EventMessage<SeckillMessageEvent.SeckillMessage> event = msg.get();
            try {
                // TODO 丢弃过期数据
                if (event.getTimestamp().isBefore(Instant.now())) {
                    log.info("Kafka 消息过期，已丢弃! Topic:{}, Message:{}", topic, msg);
                } else {
                    // 接收到消息后的逻辑处理
                    // 应该在执行完所有消费业务逻辑之后，再发送消费确认。
                    // 从而避免消息丢失
                    seckillService.seckill(event.getData());
                    log.info("Kafka 消费成功! Topic:{}, Message:{}", topic, msg);
                }
                // 确认消息完成，手动管理 ACK，当抛出异常时，消息会进行重试
                ack.acknowledge();
            } catch (Exception e) {
                e.printStackTrace();
                log.error("Kafka 消费异常！Topic:{}, Message:{}", topic, msg);
            }
        }
    }
}
