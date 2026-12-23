package com.showroom.erp.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Value("${info.app.name:Showroom ERP}")
    private String appName;

    @Value("${info.app.description:EV Dealership and Showroom Management System}")
    private String appDescription;

    @Value("${info.app.version:0.1.0-SNAPSHOT}")
    private String appVersion;

    @Bean
    public OpenAPI showroomErpOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(appName + " API")
                        .description(appDescription)
                        .version(appVersion));
    }
}
