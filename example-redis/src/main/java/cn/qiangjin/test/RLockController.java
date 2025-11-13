package cn.qiangjin.test;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Scanner;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RestController
@RequestMapping("/r-lock")
public class RLockController {

    private final static Logger log = LoggerFactory.getLogger(RLockController.class);
    /** 建议使用清晰的层次结构，避免 key 冲突。如 "业务域:子域:标识符" */
    private final static String redis_prefix = "order:";

    @Autowired
    private RedissonClient redissonClient;

    @PostMapping
    public void testRedisLock() {
        RLock rLock = redissonClient.getLock(redis_prefix + "stock");
        try {
            // 1. 占位，在 redis 中生成 key 是 order:stock 的 Hash 结构，value 如：
            //  key：    UUID:ThreadId   UUID 在应用启动时生成，是 final 的。该结构可以确保 “释放别人的锁”
            //  value：  1               代表重入次数
            // 2. 发布-订阅，订阅 UUID:ThreadId 信息，
            // 3. 续约，AsyncExecutor
            // 4. 获取锁后，取消订阅
            rLock.lock();
            log.info("comme in.");
            new Scanner(System.in).next();
        } finally {
            // 1. 取消占位
            rLock.unlock();
            log.info("release lock.");
        }
    }
}
