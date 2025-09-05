package com.project.HotelMajesticIn.repo;

import com.project.HotelMajesticIn.entity.Booking;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends CrudRepository<Booking,Long> {

    List<Booking> findByRoomId(Long roomId);

    List<Booking> findAll(Sort sort);

    Optional<Booking> findByBookingConfirmationCode(String confirmationCode);

    List<Booking> findByUserId(Long userId);


}
