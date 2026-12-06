package com.project.ingestion_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${simulation.endpoint}")
    private String ingestionEndpoint;

    @Bean
    public RestClient restClient(){
        return RestClient.builder()
                .baseUrl(ingestionEndpoint)
//                .requestInterceptor((request, body, execution) -> {
//
//                    System.out.println("URI: " + request.getURI());
//                    System.out.println("Method: " + request.getMethod());
//                    System.out.println("Headers: " + request.getHeaders());
//                    System.out.println("Body: " + new String(body));
//
//                    return execution.execute(request, body);
//                })
                .build();
    }
}
