package cn.qiangjin.seckill.service.impl;

import cn.qiangjin.seckill.dto.Seckill;
import cn.qiangjin.seckill.event.EventPublisher;
import cn.qiangjin.seckill.event.SeckillMessageEvent;
import cn.qiangjin.seckill.service.SeckillService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.redisson.api.RBitSet;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RequiredArgsConstructor
@Slf4j
@Service
public class SeckillServiceImpl extends SeckillMessageEvent implements SeckillService {

    private static final String rediss_key = "seckill:product";

    private final RedissonClient redissonClient;
    private final EventPublisher eventPublisher;

    @Override
    public String seckill(Seckill seckill) {
        // 查看库存
//        if () {
//            return null;
//        }

        String requestId = RandomStringUtils.random(11);
        eventPublisher.publish(this.topic(), this.buildEventMessage(SeckillMessage.builder()
                .userId("1")
                .amount(1)
                .productId(1L)
                .requestId(requestId)
                .build()));
        redissonClient.getMap(rediss_key).put(requestId, Seckill.State.WAITING);
        redissonClient.getBloomFilter(rediss_key).add(requestId);
        return requestId;
    }

    @Override
    public void seckill(SeckillMessageEvent.SeckillMessage seckillMessage) throws RuntimeException {
        // 校验库存
//        if (/* 库存不足 */) {
//            return;
//        }

        RLock lock = redissonClient.getLock(rediss_key);
        if (lock.tryLock()) {
            lock.lock();
            try {
                // do sth.
                // 校验库存


                // 将秒杀结果放入 Redis
                redissonClient.getMap(rediss_key).put(seckillMessage.getRequestId(), Seckill.State.SUCCESS);
                // 维护布隆过滤器
                redissonClient.getBloomFilter(rediss_key).add(seckillMessage.getRequestId());
            } catch (Exception ex) {
                redissonClient.getMap(rediss_key).put(seckillMessage.getRequestId(), Seckill.State.CANCEL);
                log.error("秒杀异常");
            }
            finally {
                lock.unlock();
            }
        } else {
            throw new RuntimeException("尝试获取锁失败");
        }
    }

    @Override
    public Seckill.State getSeckillState(String requestId) {
        // 从 BloomFilter 及 redis 中查询 请求结果
        if (!redissonClient.getBloomFilter(rediss_key).contains(requestId) ||
                !redissonClient.getMap(rediss_key).containsKey(requestId)) {
            return Seckill.State.WAITING;
        }

        return (Seckill.State) redissonClient.getMap(rediss_key).get(requestId);
    }

    public  void main(String[] args) {
        long userId = 1001L;
        // 记录在 2023-10-01 活跃的用户
        RBitSet bitSet = redissonClient.getBitSet("active:2023-10-01");
        boolean set = bitSet.set(userId);
        long size = bitSet.size();

        boolean b = bitSet.get(userId);
    }
}
