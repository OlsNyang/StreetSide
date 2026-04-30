package com.streetside.backend.service;

import com.streetside.backend.domain.PointType;
import com.streetside.backend.domain.StreetPoint;
import com.streetside.backend.dto.PointRegisterRequest;
import com.streetside.backend.repository.StreetPointRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Point;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class StreetPointServiceTest {

    @Mock
    private StreetPointRepository repository;

    @InjectMocks
    private StreetPointService service;

    private PointRegisterRequest request;
    private String ownerId = "user-123";

    @BeforeEach
    void setUp() {
        request = new PointRegisterRequest();
        request.setName("Test Shop");
        request.setDescription("Test Description");
        request.setType(PointType.SHOP);
        request.setLatitude(37.123456);
        request.setLongitude(127.123456);
    }

    @Test
    @DisplayName("Should successfully register a point when no other points are within 10m")
    void registerPoint_Success() {
        // given
        given(repository.findByLocationNear(any(Point.class), any(Distance.class)))
                .willReturn(Flux.empty());
        given(repository.save(any(StreetPoint.class)))
                .willAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        // when
        Mono<StreetPoint> result = service.registerPoint(request, ownerId);

        // then
        StepVerifier.create(result)
                .expectNextMatches(point -> 
                    point.getName().equals(request.getName()) &&
                    point.getOwnerId().equals(ownerId) &&
                    point.getLocation().getX() == request.getLongitude() &&
                    point.getLocation().getY() == request.getLatitude()
                )
                .verifyComplete();
        
        verify(repository).save(any(StreetPoint.class));
    }

    @Test
    @DisplayName("Should fail to register a point when another point exists within 10m")
    void registerPoint_Fail_AlreadyExistsNearby() {
        // given
        given(repository.findByLocationNear(any(Point.class), any(Distance.class)))
                .willReturn(Flux.just(new StreetPoint()));

        // when
        Mono<StreetPoint> result = service.registerPoint(request, ownerId);

        // then
        StepVerifier.create(result)
                .expectErrorMatches(throwable -> 
                    throwable instanceof RuntimeException && 
                    throwable.getMessage().equals("10미터 이내에 이미 등록된 포인트가 있습니다.")
                )
                .verify();
        
        verify(repository, never()).save(any(StreetPoint.class));
    }

    @Test
    @DisplayName("Should fail when coordinates are invalid")
    void registerPoint_Fail_InvalidCoordinates() {
        // given
        request.setLatitude(100.0);

        // when
        Mono<StreetPoint> result = service.registerPoint(request, ownerId);

        // then
        StepVerifier.create(result)
                .expectErrorMatches(throwable ->
                        throwable instanceof IllegalArgumentException &&
                                throwable.getMessage().equals("유효하지 않은 좌표입니다.")
                )
                .verify();

        verify(repository, never()).findByLocationNear(any(Point.class), any(Distance.class));
        verify(repository, never()).save(any(StreetPoint.class));
    }
}
