package com.uberms.userservice.model;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.geo.Point;

import java.time.LocalDateTime;

@Entity
@Table(name = "ride_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideRequest extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    @Column(name = "pickup_location", columnDefinition = "GEOGRAPHY(POINT, 4326")
    private Point pickupLocation;

    @Column(name = "pickup_geohash", length = 20)
    private String pickupGeohash;

    @Column(name = "dropoff_location", columnDefinition = "GEOGRAPHY(POINT, 4326)")
    private Point dropoffLocation;

    @Column(name = "dropoff_geohash", length = 20)
    private String dropoffGeohash;

    @Column(name = "request_time", columnDefinition = "TIMESTAMP DEFAULT NOW()")
    private LocalDateTime requestTime = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private RideRequestStatus status;

    @OneToOne(mappedBy = "rideRequest", cascade = CascadeType.ALL)
    private Ride ride;
}
