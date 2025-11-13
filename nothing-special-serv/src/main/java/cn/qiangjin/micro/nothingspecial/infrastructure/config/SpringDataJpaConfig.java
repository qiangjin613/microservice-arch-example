package cn.qiangjin.micro.nothingspecial.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Optional;

/**
 * Spring Data JPA 配置类
 *
 * 禁止外键
 * 禁止自动执行 DDL
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Configuration
@EnableJpaRepositories("cn.qiangjin.micro.nothingspecial.domain") // 指定 JPA Repository 位置
@EnableTransactionManagement // 开启事务
@EnableJpaAuditing // 开启审计
public class SpringDataJpaConfig {

    /**
     * 审计支持：用于填充被 @CreatedBy、@LastModifiedBy 标记的字段
     */
    @Bean
    AuditorAware<Long> auditorAware() {
        // TODO 从 JWT 中获取用户信息
        return () -> Optional.ofNullable(407L);
    }
}
