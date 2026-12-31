package ies.adminApi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	 @Bean
	     OpenAPI apiDoc() {

	        return new OpenAPI()
	                .info(new Info()
	                        .title("Ashokit REST API Documentation")
	                        .version("1.0")
	                        .description("REST API Documentation"));
	    }
}
