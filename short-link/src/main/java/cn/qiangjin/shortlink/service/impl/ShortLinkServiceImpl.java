package cn.qiangjin.shortlink.service.impl;

import cn.qiangjin.shortlink.service.ShortLinkService;
import io.opentelemetry.api.trace.Span;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@Service
public class ShortLinkServiceImpl implements ShortLinkService {

    @Override
    public CompletableFuture<String> createShortUrl(String url) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.MILLISECONDS.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.info("echo 调用, traceId: [{}], msg: [{}]", Span.current().getSpanContext().getTraceId(), url);
            return "Async Result：" + url;
        });
    }

    @Async
    @Override
    public CompletableFuture<String> createShortUrl2(String url) {
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        log.info("②");
        log.info("echo 调用, traceId: [{}], msg: [{}]", Span.current().getSpanContext().getTraceId(), url);
        return CompletableFuture.completedFuture("Async Result：" + url);
    }
}
