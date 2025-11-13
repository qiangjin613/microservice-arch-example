package cn.qiangjin.consumer.controller;

import cn.qiangjin.consumer.feign.ProviderClient;
import cn.qiangjin.consumer.service.ConsumerService;
import cn.qiangjin.provider.api.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RestController
@RequestMapping("/feign")
@RequiredArgsConstructor
public class ConsumerController {

    private final ConsumerService consumerService;
    private final ProviderClient providerClient;

    @GetMapping("/echo")
    public String echo(@RequestParam String msg) {
        return providerClient.echo(msg);
    }

    @GetMapping("/product/{id}")
    public ProductDTO getProduct(@PathVariable Long id) {
        return providerClient.getProduct(id);
    }


}
