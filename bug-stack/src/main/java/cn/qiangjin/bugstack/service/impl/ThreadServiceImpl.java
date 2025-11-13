package cn.qiangjin.bugstack.service.impl;

import cn.qiangjin.bugstack.service.ThreadService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@Service
public class ThreadServiceImpl implements ThreadService {

    @Override
    public void deadlock() {
        Object a = new Object();
        Object b = new Object();

        new Thread(() -> {
            synchronized (a) {
                log.info("获取 a，等待 b");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (b) {
                    log.info("获取 a，且获取 b");
                }
            }
        }, "t1").start();

        new Thread(() -> {
            synchronized (b) {
                log.info("获取 b，等待 a");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (a) {
                    log.info("获取 b，且获取 a");
                }
            }
        }, "t2").start();
    }
}
