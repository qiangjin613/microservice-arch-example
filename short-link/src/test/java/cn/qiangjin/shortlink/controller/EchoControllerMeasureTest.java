package cn.qiangjin.shortlink.controller;

import cn.qiangjin.shortlink.ShortlinkApp;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Test;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.concurrent.TimeUnit;

/**
 * JMH 与 Junit5 整合
 *
 * <p> 在 JMH 中，不可使用 @SpringBootTest 之类注解启动 ApplicationContext。
 * 需要以 JMH 框架为主，手动启动 ApplicationContext，将 Spring 融入 JMH 中。
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@State(Scope.Benchmark)
public class EchoControllerMeasureTest {

    @Test
    void testEcho() throws RunnerException {
        Options options = new OptionsBuilder()
                .include(EchoControllerMeasureTest.class.getSimpleName())
                // 执行线程数量，默认 1。
                // Note：如果在 Spring 应用中，使用多线程进行测试，则需要将 @State 设置为 Scope.Benchmark，否则 @Setup 方法也将执行多次
                .threads(20)
                // 进程隔离机制，每次创建新的 JVM 来进行测试，结果取均值，默认 5
                .forks(1)
                .build();
        new Runner(options).run();
    }

    private MockMvc mockMvc;

    // 只执行一次，用来初始 ApplicationContext，获取 echoController
    @Setup(Level.Trial)
    public void setUp() {
        ConfigurableApplicationContext context = SpringApplication.run(ShortlinkApp.class);
        EchoController echoController = context.getBean(EchoController.class);
        this.mockMvc = MockMvcBuilders.standaloneSetup(echoController).build();
    }

    @Benchmark
    @BenchmarkMode(Mode.Throughput)
    @OutputTimeUnit(TimeUnit.SECONDS)
    public void measureEchoThroughput() throws Exception {
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders
                // 完整的请求路径
                .get("/echo/hello")
                // 接受类型
                .accept(MediaType.APPLICATION_JSON)
                // 请求参数
                .param("msg", RandomStringUtils.random(13));

        MvcResult mvcResult = mockMvc
                .perform(requestBuilder)
                // 验证请求的HTTP状态码为200
                .andExpect(MockMvcResultMatchers.status().isOk())
                // 返回接口响应
                .andReturn();

        MockHttpServletResponse response = mvcResult.getResponse();
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        System.out.printf("[%s] %s\n", Thread.currentThread().getName(), response.getContentAsString());
        // 单线程 QPS 大约是 5
        TimeUnit.MILLISECONDS.sleep(200); // 毫秒
    }
}