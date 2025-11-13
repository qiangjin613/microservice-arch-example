package cn.qiangjin.shortlink;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@SpringBootApplication
public class ShortlinkApp {

    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(ShortlinkApp.class);
    }
}
//-javaagent:D:\Project\Java\microservice-arch-example\data\agent\skywalking-agent\skywalking-agent.jar -Dskywalking.agent.service_name=short-link -Dskywalking.collector.backend_service=localhost:11800