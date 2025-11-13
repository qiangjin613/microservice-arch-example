package cn.qiangjin.shortlink.service;

import org.springframework.scheduling.annotation.Async;

import java.util.concurrent.CompletableFuture;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public interface ShortLinkService {

    CompletableFuture<String> createShortUrl(String url);

    CompletableFuture<String> createShortUrl2(String url);

}
