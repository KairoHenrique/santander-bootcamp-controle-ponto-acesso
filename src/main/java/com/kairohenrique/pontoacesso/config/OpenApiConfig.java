package com.kairohenrique.pontoacesso.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI pontoAcessoOpenApi() {
        return new OpenAPI().info(new Info()
                .title("API de Controle de Ponto e Acesso")
                .description("REST API para jornada, usuarios, batidas de ponto e niveis de acesso.")
                .version("1.0.0")
                .contact(new Contact().name("Kairo Henrique").url("https://github.com/KairoHenrique"))
                .license(new License().name("MIT")));
    }
}
