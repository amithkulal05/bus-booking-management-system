
Deployment link:https://bus-booking-management.onrender.com/


<img width="959" height="443" alt="image" src="https://github.com/user-attachments/assets/c02bfd85-22ac-4175-969d-169cf344d88b" />






<img width="959" height="542" alt="add" src="https://github.com/user-attachments/assets/7a9a212a-36d3-46ee-b9e6-3fdadbfc316a" />

<img width="959" height="371" alt="update" src="https://github.com/user-attachments/assets/87b00eb6-37bc-47a4-b871-27e4bda7e531" />

<img width="959" height="475" alt="delete" src="https://github.com/user-attachments/assets/6e174af4-5228-46ad-b3b7-b7e627512ace" />




# Bus Travel Booking Management System

A Spring Boot REST API mini-project with MySQL, Spring Data JPA, HTML, Bootstrap 5 and Vanilla JavaScript.

## Requirements
- JDK 17 or later
- Maven 3.6+
- MySQL Server 8+
- Eclipse / Spring Tool Suite (or IntelliJ)

## Run in Eclipse / STS
1. Extract the ZIP file.
2. Open Eclipse/STS and choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted project folder and click Finish.
4. Open `src/main/resources/application.properties`.
5. Change `spring.datasource.password=YOUR_MYSQL_PASSWORD` to your actual MySQL password. If your MySQL root account has no password, leave the value empty.
6. Run `BusBookingApplication.java` as **Spring Boot App**.
7. Open `http://localhost:8080` in your browser.

The database `bus_booking_db` is created automatically because the JDBC URL contains `createDatabaseIfNotExist=true`. You can also execute `database/bus_booking_schema.sql` manually.

## REST API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/bus-bookings` | Create booking |
| GET | `/api/v1/bus-bookings` | List all bookings |
| GET | `/api/v1/bus-bookings/{id}` | Get booking by ID |
| PUT | `/api/v1/bus-bookings/{id}` | Update booking |
| DELETE | `/api/v1/bus-bookings/{id}` | Cancel booking |
| GET | `/api/v1/bus-bookings/reports/route?source=Belagavi&dest=Bengaluru` | Route report |
| GET | `/api/v1/bus-bookings/reports/date?travelDate=2026-12-01` | Date report |
| GET | `/api/v1/bus-bookings/reports/passenger?passengerName=Akshay` | Passenger report |

## Sample POST JSON
```json
{
  "passengerName": "Akshay Patil",
  "busNumber": "KA25AB1234",
  "source": "Belagavi",
  "destination": "Bengaluru",
  "travelDate": "2026-12-01",
  "seatNumber": 12,
  "ticketFare": 650.00
}
```

## Validation rules
- Source and destination must be different.
- Seat number must be from 1 through 50.
- Travel date must be today or a future date.
- A seat cannot be booked twice for the same bus and travel date. The database also enforces this uniqueness rule.

## Project structure
```
src/main/java/com/example/busbooking/
  controller/BusBookingController.java
  dto/BusBookingDTO.java
  entity/BusBooking.java
  exception/GlobalExceptionHandler.java
  exception/ResourceNotFoundException.java
  repository/BusRepository.java
  service/BusBookingService.java
  service/BusBookingServiceImpl.java
  BusBookingApplication.java
src/main/resources/
  application.properties
  static/index.html
  static/css/style.css
  static/js/app.js
database/bus_booking_schema.sql
```

## Notes
- Frontend uses Bootstrap from a CDN, so an internet connection is needed to load Bootstrap assets.
- This project is configured for Java 17 and Spring Boot 3.3.5.
- If port 8080 is already in use, change `server.port` in `application.properties`.
