package com.project.user_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
public record UserDto (
     Long id,
     String name,
     String surname,
     String email,
     String address,
     Boolean alerting,
     Double energyAlertingThreshold ){

}
