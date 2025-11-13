package cn.qiangjin.shortlink.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@SpringBootTest
@AutoConfigureMockMvc
public class EchoControllerTest {

    // Note: 在单元测试中，不要使用构造器注入，可能会导致意想不到的问题
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testEcho() throws Exception {
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders
                // 完整的请求路径
                .get("/echo/hello")
                // 接受类型
                .accept(MediaType.APPLICATION_JSON)
                // 请求参数
                .param("msg", "1");

        MvcResult mvcResult = mockMvc
                .perform(requestBuilder)
                // 验证请求的HTTP状态码为200
                .andExpect(MockMvcResultMatchers.status().isOk())
                // 返回接口响应
                .andReturn();

        MockHttpServletResponse response = mvcResult.getResponse();
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        System.out.println(response.getContentAsString());
    }
}