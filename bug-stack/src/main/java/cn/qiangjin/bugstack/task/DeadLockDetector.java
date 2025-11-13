package cn.qiangjin.bugstack.task;

import cn.qiangjin.commons.util.ThreadUtils;
import org.springframework.beans.BeansException;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.lang.NonNull;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 死锁检测
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Component
public class DeadLockDetector implements ApplicationContextAware {

    private ApplicationContext applicationContext;

    /**
     * 检测周期：每分钟执行一次
     */
    @Scheduled(cron = "* * * * * *")
    public void deadLockDetector() {
        if (!ThreadUtils.deadlockDetector()) {
            return;
        }
        // 记录日志，优雅停机 -> Docker 重启
        SpringApplication.exit(applicationContext, () -> 0);
    }

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }
}
