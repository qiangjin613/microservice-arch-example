package cn.qiangjin.micro.nothingspecial.infrastructure;

import cn.qiangjin.commons.util.IdUtils;
import cn.qiangjin.micro.nothingspecial.domain.BaseEntity;
import com.fasterxml.jackson.databind.ser.Serializers;
import org.hibernate.HibernateException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

/**
 * 用于 @GeneratedValue 的分布式 ID 生成器
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class IdGenerator implements IdentifierGenerator {

    @Override
    public Object generate(SharedSessionContractImplementor sharedSessionContractImplementor, Object o) throws HibernateException {
        if (o instanceof BaseEntity entity) {
            if (entity.getId() != null) {
                return entity.getId();
            }
        }
        return IdUtils.next();
    }
}
