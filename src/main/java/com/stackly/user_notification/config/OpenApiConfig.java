package com.stackly.user_notification.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI userNotificationOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("User Notification Preference & Delivery API")
                        .description("Backend service that manages user notification preferences "
                                + "and simulates notification delivery across EMAIL, SMS and PUSH channels.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Stackly Dev Team")
                                .email("dev@stackly.com"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Local Development Server")
                ));
    }
}