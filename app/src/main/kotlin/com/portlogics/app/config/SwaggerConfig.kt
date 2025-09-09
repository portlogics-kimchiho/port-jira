package com.portlogics.app.config

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.SecurityRequirement
import io.swagger.v3.oas.models.security.SecurityScheme
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SwaggerConfig {
    @Bean
    fun springShopOpenAPI(): OpenAPI? {
        val securityName = "bearerAuth"
        return OpenAPI()
            .info(
                Info()
                    .title("TOMS V2")
                    .description("TOMS V2 API 명세")
                    .version("v2.0.0"),
            ).addSecurityItem(SecurityRequirement().addList(securityName))
            .components(
                Components()
                    .addSecuritySchemes(
                        securityName,
                        SecurityScheme()
                            .name(securityName)
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT"),
                    ),
            )
    }
}
