package com.project.usage_service.client;

import com.project.usage_service.dto.UserDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class UserClient {

    private final RestClient restClient;

    public UserClient(@Value("${device.service.url}") String baseUrl,RestClient.Builder builder) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public UserDto getUserById(Long userId) {
        ResponseEntity<UserDto> response = restClient.get()
                .uri("/{userId}",userId)
                .retrieve()
                .toEntity(UserDto.class);
        return response.getBody();
    }
}
