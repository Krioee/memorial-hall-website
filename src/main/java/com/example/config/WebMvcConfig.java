package com.example.config;

import com.example.Interceptor.AdminInterceptor;
import com.example.Interceptor.UserInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Slf4j
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
        @Autowired
        private AdminInterceptor adminInterceptor;
        @Autowired
        private UserInterceptor userInterceptor;

        @Override
        public void addInterceptors(InterceptorRegistry registry) {
                log.info("开始注册拦截器");
                registry.addInterceptor(adminInterceptor)
                                .addPathPatterns("/admin/**")
                                .excludePathPatterns(
                                                "/admin/login",
                                                "/admin/register",
                                                "/admin/logout");

                registry.addInterceptor(userInterceptor)
                                .addPathPatterns("/user/message-board",
                                                "/user/message-board/delete/**",
                                                "/user/message-board/page")
                                .excludePathPatterns(
                                                "/user/message-board/list");  // 公开访问，不需要登录
        }
}
