package cn.qiangjin.micro.nothingspecial.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * JavaBean 领域对象的共同基类，定义了通用属性和其访问字段
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1833702960329970638L;

    @Id
    @GeneratedValue(generator = "IdGenerator")
    @GenericGenerator(name = "IdGenerator", strategy = "cn.qiangjin.micro.nothingspecial.infrastructure.IdGenerator")
    private Long id;

    /**
     * 时间戳
     */
    // 时间戳是时间戳是绝对、无时区的数字，记录的是从 UTC 1970-01-01 00:00:00 开始的秒数
    // 一般在数据库中存储的时间不带时区，而 GMT 是零时区 (UTC+0)，时间戳数值直接对应 GMT 时间，北京时间则是 UTC+8
    @CreatedDate
    private Instant gmtCreate;

    @LastModifiedDate
    private Instant gmtModified;

    @JsonSerialize()
    @CreatedBy
    private Long createdBy;

    @LastModifiedBy
    private Long modifiedBy;
}
