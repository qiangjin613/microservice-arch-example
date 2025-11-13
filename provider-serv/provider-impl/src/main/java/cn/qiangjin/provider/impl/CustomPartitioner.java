package cn.qiangjin.provider.impl;

import org.apache.kafka.clients.producer.Partitioner;
import org.apache.kafka.clients.producer.RoundRobinPartitioner;
import org.apache.kafka.common.Cluster;
import org.apache.kafka.common.PartitionInfo;

import java.util.List;
import java.util.Map;

/**
 * 自定义分区器
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class CustomPartitioner implements Partitioner {

    @Override
    public int partition(String topic, Object key, byte[] keyBytes, Object value, byte[] valueBytes, Cluster cluster) {
        List<PartitionInfo> partitionInfos = cluster.partitionsForTopic(topic);
        if (key instanceof String) {
            String k = (String) key;
            if (k.startsWith("order_")) {
                return 0;
            }
        }
        return new RoundRobinPartitioner().partition(topic, key, keyBytes, value, valueBytes, cluster);
    }

    @Override
    public void close() {

    }

    @Override
    public void configure(Map<String, ?> configs) {

    }
}
