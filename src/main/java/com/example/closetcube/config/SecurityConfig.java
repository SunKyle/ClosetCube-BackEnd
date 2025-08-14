package com.example.closetcube.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * 安全配置类
 * 用于配置应用程序的安全设置，包括认证和授权规则
 */
@Configuration
public class SecurityConfig {

    // 配置安全过滤链，禁用默认安全机制
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 允许所有请求访问（无需认证）
                .authorizeHttpRequests(authorize -> authorize
                        .anyRequest().permitAll()
                )
                // 禁用CSRF保护（默认开启，禁用后更彻底关闭安全限制）
                .csrf(csrf -> csrf.disable())
                // 禁用HTTP Basic认证（如果需要）
                .httpBasic(httpBasic -> httpBasic.disable())
                // 禁用表单登录（如果需要）
                .formLogin(formLogin -> formLogin.disable());

        return http.build();
    }
}