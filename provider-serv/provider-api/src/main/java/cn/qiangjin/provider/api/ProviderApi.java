package cn.qiangjin.provider.api;

import cn.qiangjin.provider.api.dto.ProductDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public interface ProviderApi {

    @GetMapping("/echo")
    String echo(@RequestParam("msg") String msg);

    @GetMapping("/{productId}")
    ProductDTO getProduct(@PathVariable("productId") Long productId);
}
