package cn.qiangjin.bugstack.config;

import cn.qiangjin.bugstack.config.ref.ClassA;
import cn.qiangjin.bugstack.config.ref.ClassB;
import cn.qiangjin.bugstack.config.ref.ClassC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Component
public class BugConfig {

    @Autowired
    private ClassB classB;

    @Bean
    public ClassA classA() {
        // 下面的写法不影响项目启动，但是使用的不是注入到 IoC 中的 ClassB，而是会创建一个新的 ClassB 实例
//        return new ClassA(classB());

        // 正例：
        return new ClassA(classB);
    }

    @Bean
    public ClassB classB() {
        return new ClassB();
    }

    /**
     * 不建议使用 @Bean + private 的组合，这会导致 CGLib 动态代理失效，且破坏单例行为
     */
    @Bean
    private ClassC classC() {
        return new ClassC();
    }
}
