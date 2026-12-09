package com.project.usage_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${device.service.url}")
    private String deviceServiceBaseUrl;

    @Bean
    public RestClient.Builder restClient(){
        return RestClient.builder();
    }
}
