package cl.fonasa.bas;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

import java.util.Collections;

@Configuration
public class ConfiguracionFactory {

  @Bean
  public Docket api() {
    return new Docket(DocumentationType.SWAGGER_2)
        .select()
        .apis(RequestHandlerSelectors.basePackage("cl.fonasa.bas.api"))
        .paths(PathSelectors.any())
        .build()
        .apiInfo(apiInfo());
  }

  private ApiInfo apiInfo() {
    return new ApiInfo(
        "API Multiprestador",
        "API para la generación de Servicios Multiprestador",
        "API v1",
        "Terms of service",
        new Contact("Pedro Carrasco", "www.fonasa.cl", "pacarrasco@fonasa.cl"),
        "License of API", "API license URL", Collections.emptyList());

  }

}
