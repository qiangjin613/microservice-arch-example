package cn.qiangjin.consumer.service.impl;

import cn.qiangjin.consumer.feign.ProviderClient;
import cn.qiangjin.consumer.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Service
@RequiredArgsConstructor
public class ConsumerServiceImpl implements ConsumerService {

    private final ProviderClient providerClient;

    @Override
    public String echo(String msg) {
        return providerClient.echo(msg);
    }
}
