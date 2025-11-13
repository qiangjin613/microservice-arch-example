package cn.qiangjin.seckill.controller;

import cn.qiangjin.seckill.dto.Seckill;
import cn.qiangjin.seckill.service.SeckillService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("")
public class SeckillController {

    private final SeckillService seckillService;

    /**
     * 商品秒杀（后端服务代理，提交 Kafka 消息）
     *
     * @return requestId
     */
    @PostMapping("/seckill")
    public String seckill(Seckill seckill) {
        return seckillService.seckill(seckill);
    }

    /**
     * 获取秒杀结果
     */
    @GetMapping("/seckill/{requestId}")
    public Seckill.State getSeckillState(@PathVariable Long requestId) {
        return Seckill.State.CANCEL;
    }
}
