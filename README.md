## 模块说明

### short-link

短链服务，其目的是对高并发技术实践。

### seckill

秒杀服务，其目的是对高并发、分布式锁解决方案实践。

对比于 short-link，多了同步等控制。

### bug-stack

用于复现常见系统问题。然后使用监控系统再次进行排查。

JVM：
- OOM：


### gis-serv

GIS 服务，技术栈：
- PostGIS + JPA




### 说明

1. 项目构建可使用可以使用 Cloud Native App Initializer（https://start.aliyun.com/） 进行搭建，避免 Spring Boot、Spring Cloud、Spring Cloud Alibaba 兼容性问题。
2. 使用 docker-compose 搭建基础服务环境。


### FQA

#### Maven

1. `<packaging>pom</packaging>` 代表什么？


2. `<scope>import</scope>` 代表什么？


3. 为什么要使用 `<relativePath>../pom.xml</relativePath>`？



4. 在子模块中还有必要定义父 pom 中已定义的变量吗？

如果在 Parent 中已经定义了相关变量，子类中一般不需要重复定义。如：
```xml
<!-- patent pom 定义-->
<properties>
    <java.version>17</java.version>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <project.reporting.outputEncoding>UTF-8</project.reporting.outputEncoding>
</properties>
<!-- 子 pom 中无须定义，除非是要重写改配置 -->
```
如果对此感到疑惑，可以在子模块的中通过 Effective POM 来确定最终生效的 pom。