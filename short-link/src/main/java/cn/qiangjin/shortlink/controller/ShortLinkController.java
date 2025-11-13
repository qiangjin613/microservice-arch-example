package cn.qiangjin.shortlink.controller;

import cn.qiangjin.shortlink.service.ShortLinkService;
import io.opentelemetry.api.trace.Span;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import java.util.concurrent.Callable;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@RestController
@RequestMapping("/s")
@RequiredArgsConstructor
public class ShortLinkController {

    private final ShortLinkService shortLinkService;

    @Cacheable(cacheNames = "myCaffeineCache")
    @GetMapping("/hello")
    public Callable<String> testAsync(@RequestParam String msg) {
//        log.info("echo 调用, traceId: [{}], msg: [{}]", Span.current().getSpanContext().getTraceId(), msg);
        return () -> "hello, " + msg;
    }

    @GetMapping("/hello2")
    public DeferredResult<String> testAsync2(@RequestParam String msg) {
        log.info("echo 调用, traceId: [{}], msg: [{}]", Span.current().getSpanContext().getTraceId(), msg);
        // 转为异步调用，不阻塞 Web 容器线程
        DeferredResult<String> deferredResult = new DeferredResult<>();
        shortLinkService.createShortUrl(msg).whenComplete((result, throwable) -> {
            if (throwable != null) {
                deferredResult.setErrorResult(throwable);
            } else {
                deferredResult.setResult(result);
            }
        });
        return deferredResult;
    }


    @GetMapping("/hello3")
    public DeferredResult<String> testAsync3(@RequestParam String msg) {
        log.info("echo 调用, traceId: [{}], msg: [{}]", Span.current().getSpanContext().getTraceId(), msg);
        // 转为异步调用，不阻塞 Web 容器线程
        DeferredResult<String> deferredResult = new DeferredResult<>();
        log.info("①");
        shortLinkService.createShortUrl2(msg).whenComplete((result, throwable) -> {
            if (throwable != null) {
                deferredResult.setErrorResult(throwable);
            } else {
                deferredResult.setResult(result);
            }
        });
        log.info("③");
        return deferredResult;
    }
}
