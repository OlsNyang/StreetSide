package com.streetside.backend.controller;

import com.streetside.backend.domain.PointType;
import com.streetside.backend.domain.StreetPoint;
import com.streetside.backend.dto.PointRegisterRequest;
import com.streetside.backend.service.StreetPointService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;

@WebFluxTest(StreetPointController.class)
class StreetPointControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private StreetPointService service;

    @Test
    @DisplayName("POST /api/v1/points should return 200 OK on success")
    void registerPoint_Success() {
        PointRegisterRequest request = new PointRegisterRequest();
        request.setName("Test Shop");
        request.setType(PointType.SHOP);
        request.setLatitude(37.0);
        request.setLongitude(127.0);

        given(service.registerPoint(any(PointRegisterRequest.class), eq("user-123")))
                .willReturn(Mono.just(StreetPoint.builder().name("Test Shop").build()));

        webTestClient.post()
                .uri("/api/v1/points")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Test Shop");
    }

    @Test
    @DisplayName("POST /api/v1/points should return 400 Bad Request when validation fails (empty name)")
    void registerPoint_Fail_Validation() {
        PointRegisterRequest request = new PointRegisterRequest();
        // missing name, type, latitude, longitude

        webTestClient.post()
                .uri("/api/v1/points")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isBadRequest();
    }
}
