package cn.qiangjin.consumer.feign;

import cn.qiangjin.provider.api.ProviderApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@FeignClient(name = "provider-serv", path = "/feign")
public interface ProviderClient extends ProviderApi {
}
