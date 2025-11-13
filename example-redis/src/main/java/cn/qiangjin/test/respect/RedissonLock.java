package cn.qiangjin.test.respect;

import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class RedissonLock implements Lock {

    /** 用于 “续约” */
    private static final ScheduledExecutorService renewalScheduler = Executors.newSingleThreadScheduledExecutor();
    /** redis Key */
    private String name;
    /** redis value */
    private String id;

    public RedissonLock(String name) {
        this.name = name;
        this.id = UUID.randomUUID().toString() + Thread.currentThread().getId();
        renewalScheduler.scheduleAtFixedRate(this::renewalScheduler, 10L, 10L, TimeUnit.SECONDS);
    }

    public Lock getLock(String name) {
        return new RedissonLock(name);
    }

    @Override
    public void lock() {

    }

    @Override
    public void lockInterruptibly() throws InterruptedException {

    }

    @Override
    public boolean tryLock() {
        return false;
    }

    @Override
    public boolean tryLock(long time, TimeUnit unit) throws InterruptedException {
        return false;
    }

    @Override
    public void unlock() {

    }

    @Override
    public Condition newCondition() {
        return null;
    }

    private void renewalScheduler() {
        // 对 redis key 续约

    }
}
