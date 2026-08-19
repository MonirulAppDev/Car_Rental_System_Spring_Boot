package org.example.car_rental_management.repository;

import org.example.car_rental_management.entity.BookingEntity;
import org.example.car_rental_management.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    @Query("SELECT b FROM BookingEntity b WHERE b.car.id = :carId " + "AND b.bookingStatus IN :statuses " + "AND b.pickupDate <= :returnDate " + "AND b.returnDate >= :pickupDate")
    List<BookingEntity> findOverlappingBookings(@Param("carId") Long carId, @Param("pickupDate") LocalDateTime pickupDate, @Param("returnDate") LocalDateTime returnDate, @Param("statuses") List<BookingStatus> statuses);
}
