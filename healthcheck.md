- skywalking-oap-server: http://localhost:12800/healthcheck
- elasticsearch: http://localhost:9200

# 分布式解决方案

### 分布式任务调度平台：XXL-JOB

使用 BEAN 模式执行任务，同时添加 `@ConditionalOnProperty(prefix = "xxl", name = "job.enabled", havingValue = "true")` 条件注入，
当自定义配置 `xxl.job.enabled=true` 时，启动 XXL-Job。

### 分布式事务解决方案：Seata、Kafka & 事务表

### 分布式锁：Redisson、Cour


# 高性能设计

## 分流

## 缓存

Local Cache：Caffeine，同时与 Spring Cache、JVM 整合（weakRef），淘汰策略（Win-lrf），命中率监控（）
Redis：集群部署，标签分布（user:user.iphone），

## 消峰：Kafka

1. 手动管理 ack

问题：
1. 扩容注意事项

# 项目配置

1. Tomcat 线程数
2. 

# 高可用设计

重试、限流、



# 可观测性设计

## Prometheus：监控（预警）系统和时间序列数据库

添加 Spring Boot Actuator 与 micrometer，暴露 prometheus 端点，如下：
```xml
        <!-- 添加 Spring Boot Actuator -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <!-- 向 Actuator 中添加 prometheus 端点 -->
        <dependency>
            <groupId>io.micrometer</groupId>
            <artifactId>micrometer-registry-prometheus</artifactId>
        </dependency>
```

## Loki：日志聚合方案

1. 使用 Micrometer + OTel（OpenTelemetry） 为日志添加 traceId、spanId
```xml
        <!-- 1. 微服务追踪 micrometer-tracing 门面 -->
        <dependency>
            <groupId>io.micrometer</groupId>
            <artifactId>micrometer-tracing</artifactId>
        </dependency>
        <!-- 2. Micrometer Tracing 桥接器：使用 OpenTelemetry 作为实现 -->
        <dependency>
            <groupId>io.micrometer</groupId>
            <artifactId>micrometer-tracing-bridge-otel</artifactId>
        </dependency>
```

2. 引入 logback 语法扩展 `janino`，添加 `loki.enabled` 变量，用来控制 logback-spring.xml 的 appender。如：
```xml
    <springProperty name="lokiEnable" scope="context" source="loki.enabled" />

    <!-- 输出到 Loki -->
    <if condition='Boolean.valueOf(property("lokiEnable"))'>
        <then>
            <appender name="ASYNC_LOKI" class="com.github.loki4j.logback.Loki4jAppender">
                <http>
                    <url>http://localhost:3100/loki/api/v1/push</url>
                </http>
            </appender>
            <root level="info">
                <appender-ref ref="ASYNC_LOKI" />
            </root>
        </then>
    </if>
```



## SkyWalking：APM 系统

APM 以 Java Agent 的方式引入。



## Grafana：



# 研发提效

数据库变动：Liquibase

模板代码：JHipster



# 类库

- Spring Boot Actuator：提供基础的监控指标
- Caffeine
- Gauava
- TestContainer
- janino：logback 语法扩展





# 兼容性

## Spring Cloud 与 Spring Cloud Alibaba 版本依赖关系
https://github.com/alibaba/spring-cloud-alibaba/wiki/%E7%89%88%E6%9C%AC%E8%AF%B4%E6%98%8E

## Spring Boot 与 Redisson 兼容矩阵
https://redisson.pro/docs/integration-with-spring/#spring-boot-starter

## Loki4j 与 Loki 兼容性矩阵
https://loki4j.github.io/loki-logback-appender/docs/compatibility