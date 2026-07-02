package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        // 하이픈이나 이니셜라이저 에러 없이 자바 객체(OpenAPI -> Info)를 직관적으로 생성하여 넘깁니다.
        return new OpenAPI()
                .info(new Info()
                        .title("MEGA SITE REST API 명세서")
                        .description("Nuxt 3 프론트엔드 연동을 위한 스프링부트 비동기 API 문서입니다.")
                        .version("v1.0.0"));
    }
}