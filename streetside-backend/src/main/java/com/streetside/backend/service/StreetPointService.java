package com.streetside.backend.service;

import com.streetside.backend.domain.StreetPoint;
import com.streetside.backend.dto.PointRegisterRequest;
import com.streetside.backend.repository.StreetPointRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StreetPointService {

    private final StreetPointRepository repository;

    public Mono<StreetPoint> registerPoint(PointRegisterRequest request, String ownerId) {
        if (request.getLatitude() < -90 || request.getLatitude() > 90 ||
            request.getLongitude() < -180 || request.getLongitude() > 180) {
            return Mono.error(new IllegalArgumentException("유효하지 않은 좌표입니다."));
        }

        Point location = new Point(request.getLongitude(), request.getLatitude());
        
        // 8. 위치를 등록할 때 현재 위치 근방 10미터 이내에 다른 등록된 포인트가 있으면 안됨
        Distance distance = new Distance(0.01, Metrics.KILOMETERS); // 10m = 0.01km
        
        return repository.findByLocationNear(location, distance)
                .hasElements()
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new RuntimeException("10미터 이내에 이미 등록된 포인트가 있습니다."));
                    }
                    
                    StreetPoint point = StreetPoint.builder()
                            .name(request.getName())
                            .description(request.getDescription())
                            .type(request.getType())
                            .location(new GeoJsonPoint(request.getLongitude(), request.getLatitude()))
                            .ownerId(ownerId)
                            .createdAt(LocalDateTime.now())
                            .updatedAt(LocalDateTime.now())
                            .build();
                            
                    return repository.save(point);
                });
    }

    public Flux<StreetPoint> getPointsNearby(Double longitude, Double latitude, Double radiusInKm) {
        Point location = new Point(longitude, latitude);
        Distance distance = new Distance(radiusInKm, Metrics.KILOMETERS);
        return repository.findByLocationNear(location, distance);
    }
}
