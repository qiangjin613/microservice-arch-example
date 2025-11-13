package cn.qiangjin.shortlink.config;

import io.micrometer.context.ContextExecutorService;
import io.micrometer.context.ContextSnapshot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@EnableAsync
@Configuration
public class AsyncConfig {

    /**
     * 配置用于 {@link Async} 的线程池
     */
    @Bean
    public Executor asyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor() {
//            @Override
//            protected ExecutorService initializeExecutor(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
//                ExecutorService executorService = super.initializeExecutor(threadFactory, rejectedExecutionHandler);
//                return ContextExecutorService.wrap(executorService, ContextSnapshot::captureAll);
//            }
//        };
        executor.setCorePoolSize(8);
        executor.setMaxPoolSize(8);
        executor.setKeepAliveSeconds(5);
        executor.setQueueCapacity(8);
        executor.setThreadNamePrefix("async-task-");
        // https://docs.spring.io/spring-framework/reference/integration/observability.html#observability.concepts
//        executor.setTaskDecorator(new ContextPropagatingTaskDecorator());
        executor.initialize();
        return executor;
    }
}
