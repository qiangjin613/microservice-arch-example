package cn.qiangjin.bugstack.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * 优雅停机
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@Component
public class SpringLayeredShutdown {

    /**
     * 第一步，关闭应用请求入口
     */
    @EventListener(ContextClosedEvent.class)
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public void first(ContextClosedEvent event) {
        log.info("健康检查下线");
        log.info("服务注册中心注销");
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 第二步，关闭关联组件、等待任务结束
     */
    @EventListener(ContextClosedEvent.class)
    @Order(100)
    public void second(ContextClosedEvent event) {
        log.info("关闭关联组件、等待任务结束");
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 第三步，关闭连接资源
     */
    @EventListener(ContextClosedEvent.class)
    @Order(200)
    public void releaseResource(ContextClosedEvent event) {
        log.info("关闭连接资源");
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
