package com.streetside.backend.dto;

import com.streetside.backend.domain.PointType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PointRegisterRequest {
    @NotBlank
    private String name;
    
    private String description;
    
    @NotNull
    private PointType type;
    
    @NotNull
    private Double latitude;
    
    @NotNull
    private Double longitude;
}
