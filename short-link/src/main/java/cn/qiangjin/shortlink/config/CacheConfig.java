package cn.qiangjin.shortlink.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Configuration
@EnableCaching
public class CacheConfig {

    /**
     * 系统默认缓存TTL时间：4分钟
     * 一些需要用到缓存的数据，譬如支付单，需要按此数据来规划过期时间
     */
    public static final long SYSTEM_DEFAULT_EXPIRES = 4 * 60 * 1000;

    /**
     * 当指定缓存不存在时，会使用 Manager 创建一个缓存
     */
    @Bean
    public CacheManager configCacheManager() {
        // 注意：如果使用 Spring Boot Actuator 暴露 cache 指标，则必须预先设置期望的缓存名称

        // 如果通过动态生成缓存名称，会导致 Spring Boot Actuator 的 cache 指标不可用
        // 如果预先设置期望的缓存名称，则会导致动态缓存失效（dynamic = false）。当使用 @Cacheable 对不存在的缓存进行操作，则不会创建新的缓存。
        // 而 dynamic 则与 Spring Boot Actuator 的 cache 指标相关。当 dynamic = false 才会生成统计数据指标
        CaffeineCacheManager manager = new CaffeineCacheManager("hello2", "myCaffeineCache");
        manager.setCaffeine(Caffeine.newBuilder()
                // 缓存最大容量
                .maximumSize(1000)
                // 写入后 4 分钟过期
                .expireAfterWrite(SYSTEM_DEFAULT_EXPIRES, TimeUnit.MILLISECONDS)
                // 启用统计功能
                .recordStats()
        );
        return manager;
    }

    /**
     * 配置业务 Cache
     */
//    @Bean("myCaffeineCache")
    public Cache getMyCaffeineCacheTTLCache() {
        return new CaffeineCache("myCaffeineCache", Caffeine.newBuilder()
                .expireAfterAccess(SYSTEM_DEFAULT_EXPIRES, TimeUnit.MILLISECONDS).recordStats().build());
    }
}
