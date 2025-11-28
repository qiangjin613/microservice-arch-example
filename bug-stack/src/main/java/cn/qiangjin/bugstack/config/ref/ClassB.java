package cn.qiangjin.bugstack.config.ref;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class ClassB {

    private static AtomicInteger cnt = new AtomicInteger(0);

    public ClassB() {
        cnt.incrementAndGet();
    }
}
