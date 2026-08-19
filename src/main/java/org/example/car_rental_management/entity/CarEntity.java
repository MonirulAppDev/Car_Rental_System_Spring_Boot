package org.example.car_rental_management.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.car_rental_management.enums.CarCategory;
import org.example.car_rental_management.enums.FuelType;
import org.example.car_rental_management.enums.Transmission;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(name = "car_rental_cars")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Builder.Default
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CarCategory category = CarCategory.VAN;

    @Builder.Default
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private FuelType fuelType = FuelType.PETROL;

    @Builder.Default
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Transmission transmission = Transmission.MANUAL;

    @Column(nullable = false)
    private Integer seatCapacity;

    @Column(nullable = false)
    private BigDecimal pricePerDay;

    @Column(nullable = false, unique = true)
    private String registrationNumber;

    @Builder.Default
    @Column(nullable = false)
    private boolean available = true;

    private String imageUrl;

    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
