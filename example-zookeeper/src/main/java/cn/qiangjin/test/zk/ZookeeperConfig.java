package cn.qiangjin.test.zk;

import lombok.Data;
import org.apache.curator.RetryPolicy;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.CuratorFrameworkFactory;
import org.apache.curator.retry.ExponentialBackoffRetry;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Data
@Configuration
@ConfigurationProperties("zookeeper")
@ConditionalOnProperty(prefix = "zookeeper", name = "enabled", havingValue = "true")
public class ZookeeperConfig {

    private String url = "localhost:2181";
    private int maxRetries = 3;
    private int baseSleepTimeMs = 1000;

    @Bean
    public CuratorFramework curatorFramework() {
        RetryPolicy retryPolicy = new ExponentialBackoffRetry(baseSleepTimeMs, maxRetries);
        CuratorFramework curatorFramework = CuratorFrameworkFactory.newClient(url, retryPolicy);
        // 必须 start，否则使用时抛出：java.lang.IllegalStateException: Expected state [STARTED] was [LATENT]] with root cause
        curatorFramework.start();
        return curatorFramework;
    }
}
