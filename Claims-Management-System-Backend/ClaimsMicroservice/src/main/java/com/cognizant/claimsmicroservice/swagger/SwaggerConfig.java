package com.ayushi.claimsmicroservice.swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 *
 * Publishes the OpenAPI description of this service. springdoc serves it at
 * /v3/api-docs and renders it at /swagger-ui.html.
 *
 */
@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI openApi() {
		return new OpenAPI().info(new Info().title("Claims Microservice API").version("v1")
				.description("Claim submission and claim status endpoints of the claims management system."));
	}

}
