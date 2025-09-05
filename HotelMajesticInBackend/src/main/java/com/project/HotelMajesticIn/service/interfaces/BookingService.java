package com.project.HotelMajesticIn.service.interfaces;

import com.project.HotelMajesticIn.dto.Response;
import com.project.HotelMajesticIn.entity.Booking;

public interface BookingService {
    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    Response findBookingByConfirmationCode(String confirmationCode);

    Response getAllBookings();

    Response cancelBooking(Long bookingId);
}
