package cn.qiangjin.shortlink.controller;

import io.opentelemetry.api.trace.Span;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@RestController
@RequestMapping("/echo")
public class EchoController {

    @Cacheable(cacheNames = "myCaffeineCache")
    @GetMapping("/hello")
    public String echo(@RequestParam String msg) {
//        log.info("echo 调用, traceId: [{}], msg: [{}]", Span.current().getSpanContext().getTraceId(), msg);
        return "hello, " + msg;
    }


    @Cacheable(cacheNames = "hello2", key = "#msg")
    @GetMapping("/hello2")
    public String echo2(@RequestParam String msg) {
        log.info("cn.qiangjin.shortlink.controller.EchoController.echo2 调用");
        System.out.println(Span.current().getSpanContext().getTraceId());
        return "hello, " + msg;
    }

}
