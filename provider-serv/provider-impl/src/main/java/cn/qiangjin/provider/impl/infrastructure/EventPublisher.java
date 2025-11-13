package cn.qiangjin.provider.impl.infrastructure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Component
public class EventPublisher {

    @Autowired
    private KafkaTemplate kafkaTemplate;

//    public void publish
}
