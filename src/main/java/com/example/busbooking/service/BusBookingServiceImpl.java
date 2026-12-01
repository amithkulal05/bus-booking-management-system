package com.example.busbooking.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.busbooking.dto.BusBookingDTO;
import com.example.busbooking.entity.BusBooking;
import com.example.busbooking.exception.ResourceNotFoundException;
import com.example.busbooking.repository.BusRepository;

@Service
@Transactional
public class BusBookingServiceImpl implements BusBookingService {
    private final BusRepository repository;
    public BusBookingServiceImpl(BusRepository repository) { this.repository = repository; }

    @Override public BusBookingDTO addBooking(BusBookingDTO dto) {
        validate(dto, null);
        BusBooking entity = new BusBooking();
        copyToEntity(dto, entity);
        return toDTO(repository.save(entity));
    }
    @Override @Transactional(readOnly=true) public List<BusBookingDTO> getAllBookings() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }
    @Override @Transactional(readOnly=true) public BusBookingDTO getBookingById(Integer id) {
        return toDTO(getEntity(id));
    }
    @Override public BusBookingDTO updateBooking(Integer id, BusBookingDTO dto) {
        BusBooking entity = getEntity(id);
        validate(dto, id);
        copyToEntity(dto, entity);
        return toDTO(repository.save(entity));
    }
    @Override public void cancelBooking(Integer id) { repository.delete(getEntity(id)); }
    @Override @Transactional(readOnly=true) public List<BusBookingDTO> findByRoute(String source, String destination) {
        return repository.findBySourceIgnoreCaseAndDestinationIgnoreCase(source, destination).stream().map(this::toDTO).toList();
    }
    @Override @Transactional(readOnly=true) public List<BusBookingDTO> findByDate(LocalDate date) {
        return repository.findByTravelDate(date).stream().map(this::toDTO).toList();
    }
    @Override @Transactional(readOnly=true) public List<BusBookingDTO> findByPassenger(String name) {
        return repository.findByPassengerNameIgnoreCase(name).stream().map(this::toDTO).toList();
    }
    private BusBooking getEntity(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + id));
    }
    private void validate(BusBookingDTO dto, Integer currentId) {
        if (dto.getSource() != null && dto.getDestination() != null && dto.getSource().trim().equalsIgnoreCase(dto.getDestination().trim()))
            throw new IllegalArgumentException("Source and destination must be different.");
        if (dto.getSeatNumber() != null && (dto.getSeatNumber() < 1 || dto.getSeatNumber() > 50))
            throw new IllegalArgumentException("Seat number must be between 1 and 50.");
        if (dto.getTravelDate() != null && dto.getTravelDate().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Travel date must be today or in the future.");
        if (dto.getBusNumber() != null && dto.getTravelDate() != null && dto.getSeatNumber() != null) {
            boolean taken = currentId == null
                ? repository.existsByBusNumberIgnoreCaseAndTravelDateAndSeatNumber(dto.getBusNumber(), dto.getTravelDate(), dto.getSeatNumber())
                : repository.existsByBusNumberIgnoreCaseAndTravelDateAndSeatNumberAndBookingIdNot(dto.getBusNumber(), dto.getTravelDate(), dto.getSeatNumber(), currentId);
            if (taken) throw new IllegalArgumentException("Seat " + dto.getSeatNumber() + " is already booked on bus " + dto.getBusNumber() + " for " + dto.getTravelDate() + ".");
        }
    }
    private void copyToEntity(BusBookingDTO d, BusBooking e) {
        e.setPassengerName(d.getPassengerName().trim()); e.setBusNumber(d.getBusNumber().trim());
        e.setSource(d.getSource().trim()); e.setDestination(d.getDestination().trim());
        e.setTravelDate(d.getTravelDate()); e.setSeatNumber(d.getSeatNumber()); e.setTicketFare(d.getTicketFare());
    }
    private BusBookingDTO toDTO(BusBooking e) {
        BusBookingDTO d = new BusBookingDTO(); d.setBookingId(e.getBookingId());
        d.setPassengerName(e.getPassengerName()); d.setBusNumber(e.getBusNumber());
        d.setSource(e.getSource()); d.setDestination(e.getDestination()); d.setTravelDate(e.getTravelDate());
        d.setSeatNumber(e.getSeatNumber()); d.setTicketFare(e.getTicketFare()); return d;
    }
}
