package com.project.usage_service.client;

import com.project.usage_service.dto.DeviceDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Component
public class DeviceClient {

    private final RestClient restClient;

    public DeviceClient(@Value("${device.service.url}") String baseUrl,RestClient.Builder builder) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public DeviceDto getDeviceById (Long deviceId) {

        ResponseEntity<DeviceDto> response = restClient.get().uri("/{deviceId}",deviceId).retrieve().toEntity(DeviceDto.class);
                ;
        return response.getBody();
    }

    public List<DeviceDto> getAllDevicesForUser(Long userId) {

        ResponseEntity<DeviceDto[]> response = restClient.get().uri("/user/{userId}",userId).retrieve().toEntity(DeviceDto[].class);
        DeviceDto[] devices = response.getBody();
        return devices == null ? List.of() : List.of(devices);
    }
}
