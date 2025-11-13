package cn.qiangjin.seckill.dto;

import lombok.Data;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Data
public class Seckill {

    private Long productId;

    /** 购买数量 */
    private Integer amount;

    /**
     * 支付状态
     */
    public enum State {
        /**
         * 等待（排队）中
         */
        WAITING,
        /**
         * 已取消
         */
        CANCEL,
        /**
         * 秒杀成功
         */
        SUCCESS
    }
}
