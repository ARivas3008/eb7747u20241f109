package com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfiguration {
    @Bean public OpenAPI customOpenAPI() { return new OpenAPI().info(new Info().title("BulkFlow Supply API").version("1.0.0")); }
}