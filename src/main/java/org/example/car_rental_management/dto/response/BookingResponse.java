package org.example.car_rental_management.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.car_rental_management.enums.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long id;
    private String carBrand;
    private String carModel;
    private String userFullName;
    private LocalDateTime pickupDate;
    private LocalDateTime returnDate;
    private BigDecimal totalPrice;
    private BookingStatus status;
}
