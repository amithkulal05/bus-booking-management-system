package com.example.busbooking.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;

public class BusBookingDTO {
    private Integer bookingId;
    @NotBlank @Size(max=100) private String passengerName;
    @NotBlank @Size(max=20) private String busNumber;
    @NotBlank @Size(max=50) private String source;
    @NotBlank @Size(max=50) private String destination;
    @NotNull @FutureOrPresent private LocalDate travelDate;
    @NotNull @Min(1) @Max(50) private Integer seatNumber;
    @NotNull @DecimalMin("0.01") @Digits(integer=8, fraction=2) private BigDecimal ticketFare;

    public Integer getBookingId(){return bookingId;} public void setBookingId(Integer v){bookingId=v;}
    public String getPassengerName(){return passengerName;} public void setPassengerName(String v){passengerName=v;}
    public String getBusNumber(){return busNumber;} public void setBusNumber(String v){busNumber=v;}
    public String getSource(){return source;} public void setSource(String v){source=v;}
    public String getDestination(){return destination;} public void setDestination(String v){destination=v;}
    public LocalDate getTravelDate(){return travelDate;} public void setTravelDate(LocalDate v){travelDate=v;}
    public Integer getSeatNumber(){return seatNumber;} public void setSeatNumber(Integer v){seatNumber=v;}
    public BigDecimal getTicketFare(){return ticketFare;} public void setTicketFare(BigDecimal v){ticketFare=v;}
}
