package cn.qiangjin.consumer.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Configuration
@EnableFeignClients(basePackages = "cn.qiangjin.consumer.feign")
public class OpenFeignConfig {

    // TODO 向 请求中，统一添加版本、权限认证信息
}
