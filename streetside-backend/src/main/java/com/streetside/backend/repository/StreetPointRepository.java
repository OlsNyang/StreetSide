package com.streetside.backend.repository;

import com.streetside.backend.domain.StreetPoint;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface StreetPointRepository extends ReactiveMongoRepository<StreetPoint, String> {
    Flux<StreetPoint> findByLocationNear(Point location, Distance distance);
}
