package cn.qiangjin.test.zk;

import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.locks.InterProcessMutex;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RestController
@RequestMapping("/zk")
public class Controller {

    private final long maxWait = 30;
    private final TimeUnit waiUnit = TimeUnit.SECONDS;

    @Autowired
    private CuratorFramework client;

    /**
     * Shared Reentrant Lock
     */
    @PostMapping("/shared-reentrant-lock")
    public void testLock() {
        InterProcessMutex lock = new InterProcessMutex(client, "/lock/order/stock");
        try {
            // 生成一个 /lock/order/stock 目录，存随机数据
            if (lock.acquire(maxWait, waiUnit)) {
                try {
                    // do some work inside the critical section here
                    new Scanner(System.in).next();
                } finally {
                    lock.release();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
