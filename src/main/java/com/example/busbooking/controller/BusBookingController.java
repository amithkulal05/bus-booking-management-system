package com.example.busbooking.controller;

import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.busbooking.dto.BusBookingDTO;
import com.example.busbooking.service.BusBookingService;

@RestController
@RequestMapping("/api/v1/bus-bookings")
@CrossOrigin(origins = "*")
public class BusBookingController {
    private final BusBookingService service;
    public BusBookingController(BusBookingService service) { this.service = service; }

    @PostMapping public ResponseEntity<BusBookingDTO> add(@Valid @RequestBody BusBookingDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addBooking(dto));
    }
    @GetMapping public List<BusBookingDTO> all() { return service.getAllBookings(); }
    @GetMapping("/{id}") public BusBookingDTO get(@PathVariable Integer id) { return service.getBookingById(id); }
    @PutMapping("/{id}") public BusBookingDTO update(@PathVariable Integer id, @Valid @RequestBody BusBookingDTO dto) {
        return service.updateBooking(id, dto);
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.cancelBooking(id); return ResponseEntity.noContent().build();
    }
    @GetMapping("/reports/route") public List<BusBookingDTO> route(@RequestParam String source, @RequestParam("dest") String destination) {
        return service.findByRoute(source, destination);
    }
    @GetMapping("/reports/date") public List<BusBookingDTO> date(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate travelDate) {
        return service.findByDate(travelDate);
    }
    @GetMapping("/reports/passenger") public List<BusBookingDTO> passenger(@RequestParam String passengerName) {
        return service.findByPassenger(passengerName);
    }
}
