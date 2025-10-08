package com.hardwarerental.booking.repository;


import com.hardwarerental.booking.model.Booking;
import com.hardwarerental.booking.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByRenterId(Long renterId);
    List<Booking> findByOwnerId(Long ownerId);
    List<Booking> findByHardwareId(Long hardwareId);
    List<Booking> findByStatus(BookingStatus status);
}
