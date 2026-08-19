package org.example.car_rental_management.dto.response;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.car_rental_management.enums.CarCategory;
import org.example.car_rental_management.enums.FuelType;
import org.example.car_rental_management.enums.Transmission;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CarResponse {
    private Long id;
    private String brand;
    private String model;
    private CarCategory category;
    private FuelType fuelType;
    private Transmission transmission;
    private Integer seatCapacity;
    private BigDecimal pricePerDay;
    private String registrationNumber;
    private String imageUrl;
    private boolean available;
}
