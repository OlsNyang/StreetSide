package com.streetside.backend.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexType;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "street_points")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StreetPoint {

    @Id
    private String id;

    private String name;

    private String description;

    private PointType type;

    @GeoSpatialIndexed(type = GeoSpatialIndexType.GEO_2DSPHERE)
    private GeoJsonPoint location;

    private String ownerId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
