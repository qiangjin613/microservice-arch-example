package cn.qiangjin.provider.api.dto;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class ProductDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = -22725080424135653L;

    private Long productId;

    private String productName;

    private String productDesc;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDesc() {
        return productDesc;
    }

    public void setProductDesc(String productDesc) {
        this.productDesc = productDesc;
    }
}
