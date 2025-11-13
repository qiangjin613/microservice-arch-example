package cn.qiangjin.seckill.service;

import cn.qiangjin.seckill.dto.Seckill;
import cn.qiangjin.seckill.event.SeckillMessageEvent;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public interface SeckillService {

    /**
     * 秒杀请求
     *
     * <p> 向 Kafka 发送秒杀消息
     */
    String seckill(Seckill seckill);

    /**
     * 执行秒杀逻辑
     *
     * <p> 从 Kafka 监听秒杀事件，执行秒杀逻辑；将秒杀结果存入 Redis。
     *
     * @param seckillMessage 秒杀消息（事件）
     */
    void seckill(SeckillMessageEvent.SeckillMessage seckillMessage) throws RuntimeException;

    /**
     * 获取秒杀结果
     *
     * <p> 从 Redis 获取秒杀结果
     *
     * @param requestId 初次请求编码
     * @return 秒杀结果
     */
    Seckill.State getSeckillState(String requestId);
}
