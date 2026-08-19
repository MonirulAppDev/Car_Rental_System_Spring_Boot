package org.example.car_rental_management.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;
import org.example.car_rental_management.enums.CarCategory;
import org.example.car_rental_management.enums.FuelType;
import org.example.car_rental_management.enums.Transmission;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarRequest {
    @NotBlank(message = "Brand is required")
    private String brand;

    @NotBlank(message = "Model is required")
    private String model;

    @NotNull(message = "Car category is required")
    private CarCategory category;

    @NotNull(message = "Fuel type is required")
    private FuelType fuelType;

    @NotNull(message = "Transmission is required")
    private Transmission transmission;

    @NotNull(message = "Seat capacity is required")
    @Min(value = 1, message = "Seat capacity must be at least 1")
    private Integer seatCapacity;

    @NotNull(message = "Price is required")
    @Positive(message = "Price per day must be positive")
    private BigDecimal pricePerDay;

    @NotBlank(message = "Registration number is required")
    @Size(min = 8, message = "Registration number must be at least 8 characters")
    private String registrationNumber;

    private String imageUrl;
}
