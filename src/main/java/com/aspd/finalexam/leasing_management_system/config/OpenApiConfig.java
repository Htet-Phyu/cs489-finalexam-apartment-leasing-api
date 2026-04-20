package com.aspd.finalexam.leasing_management_system.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI leasingSystemOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Leasing Management System API")
                        .version("1.0")
                        .description("CS489 Final Exam backend for apartment leasing management"));
    }
}
