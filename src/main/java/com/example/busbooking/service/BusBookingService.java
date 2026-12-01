package com.example.busbooking.service;

import java.time.LocalDate;
import java.util.List;
import com.example.busbooking.dto.BusBookingDTO;

public interface BusBookingService {
    BusBookingDTO addBooking(BusBookingDTO dto);
    List<BusBookingDTO> getAllBookings();
    BusBookingDTO getBookingById(Integer id);
    BusBookingDTO updateBooking(Integer id, BusBookingDTO dto);
    void cancelBooking(Integer id);
    List<BusBookingDTO> findByRoute(String source, String destination);
    List<BusBookingDTO> findByDate(LocalDate date);
    List<BusBookingDTO> findByPassenger(String passengerName);
}
