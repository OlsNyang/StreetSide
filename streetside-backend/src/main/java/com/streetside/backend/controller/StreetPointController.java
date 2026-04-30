package com.streetside.backend.controller;

import com.streetside.backend.domain.StreetPoint;
import com.streetside.backend.dto.PointRegisterRequest;
import com.streetside.backend.service.StreetPointService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/points")
@RequiredArgsConstructor
public class StreetPointController {

    private final StreetPointService service;

    @PostMapping
    public Mono<StreetPoint> registerPoint(@Valid @RequestBody PointRegisterRequest request) {
        // TODO: SecurityContext에서 실제 userId 가져오기
        String mockUserId = "user-123";
        return service.registerPoint(request, mockUserId);
    }

    @GetMapping("/nearby")
    public Flux<StreetPoint> getPointsNearby(
            @RequestParam Double longitude,
            @RequestParam Double latitude,
            @RequestParam(defaultValue = "1.0") Double radius) {
        return service.getPointsNearby(longitude, latitude, radius);
    }
}
