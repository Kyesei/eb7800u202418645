package com.agroflow.irrigation.platform.u202418645.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI agroFlowPlatformOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("AgroFlow Irrigation Platform API")
                        .description("RESTful API for water supply stations and irrigation supply orders.")
                        .version("1.0.0")
                        .contact(new Contact().name("Kelber Yamir Sandoval Aiquipa")));
    }
}