package cn.qiangjin.commons.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Arrays;

/**
 * 线程工具，含：死锁探测、ShutdownHook
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class ThreadUtils {

    private final static Logger log = LoggerFactory.getLogger(ThreadUtils.class);

    private ThreadUtils() {
    }

    private final static ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();

    /**
     * 限制：只能检测多个线程间互相等待的死锁场景
     */
    public static boolean deadlockDetector() {
        long[] deadlockedThreads = threadMXBean.findDeadlockedThreads();
        // （已弃用）findMonitorDeadlockedThreads 只能检测 synchronized 的死锁，而
        // （一定要用）findDeadlockedThreads 既能检测 synchronized，也能检测 java.util.concurrent 锁的死锁
//        threadMXBean.findMonitorDeadlockedThreads();
        if (deadlockedThreads != null) {
            log.error("Deadlock detected.");
            log.error("Deadlock threadInfo: {}.", Arrays.toString(threadMXBean.getThreadInfo(deadlockedThreads)));
            // TODO 添加 ThreadDump 文件
            return true;
        }
        return false;
    }

    public static void addShutdownHook(Runnable runnable) {
        Runtime.getRuntime().addShutdownHook(new Thread(runnable));
    }
}
