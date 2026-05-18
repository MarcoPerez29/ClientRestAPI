package com.ebac.modulo44.feign.telefono;

import com.ebac.modulo44.feign.usuario.FeignApiClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class FeignConfigurationTelefono {

    @Value("${api.url}")
    private String apiUrl;

    private final ObjectMapper mapper;

    public FeignConfigurationTelefono() {
        mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
    }

    @Bean(name = "feignApiClientTelefono")
    FeignApiClientTelefono getTelefonoClient() {
        return Feign.builder()
                .encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder())
                .target(FeignApiClientTelefono.class, apiUrl);
    }

    @Bean(name = "apiUrl")
    String getApiUrl() {
        return apiUrl;
    }
}
