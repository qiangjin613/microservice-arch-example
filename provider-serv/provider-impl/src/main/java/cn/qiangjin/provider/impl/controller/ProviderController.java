package cn.qiangjin.provider.impl.controller;

import cn.qiangjin.provider.api.ProviderApi;
import cn.qiangjin.provider.api.dto.ProductDTO;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RequestMapping("/feign")
@RestController
public class ProviderController implements ProviderApi {

    @Override
    public String echo(String msg) {
        return "想你的风吹到了 Provider[callback: " + msg + "]";
    }

    @Override
    public ProductDTO getProduct(Long productId) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setProductId(new Random().nextLong());
        return productDTO;
    }
}
