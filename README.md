# Bus booking System

A web-based Bus Booking System developed using Java, Spring Boot, MySQL, HTML, CSS, JavaScript and Bootstrap.

The Bus Booking System allows users to explore available buses, search routes, select travel dates, choose seats, book tickets and manage their bookings.

## 1. Key Features

- Interactive dashboard displaying booking information.
- Browse available buses.
- Search buses based on source, destination and journey date.
- View bus details and availability.
- Select available seats.
- Book bus tickets.
- Automatic calculation of total ticket amount.
- View and manage bookings.
- Update or cancel bookings.
- Prevent duplicate seat bookings.
- Display booking details and reports.

## 2. Technologies Used

| Component | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| UI Framework | Bootstrap |
| Backend | Java, Spring Boot |
| Database | MySQL |
| ORM | Spring Data JPA / Hibernate |
| Build Tool | Maven |
| IDE | Eclipse / Spring Tools |
| Version Control | Git and GitHub |

## 3. Project Architecture

The application follows a layered architecture:

- **Presentation Layer:** Handles user requests and displays application pages.
- **Controller Layer:** Handles incoming requests.
- **Business Layer:** Processes booking and bus-related operations.
- **Persistence Layer:** Communicates with the database.
- **Entity Layer:** Represents bus and booking details.
- **Database Layer:** MySQL stores application data.

## 4. Database Setup

### Prerequisites

- JDK 17 or later
- MySQL 8
- Eclipse IDE or Spring Tools
- Maven

### Create the Database

Start MySQL and execute:

```sql
CREATE DATABASE bus_booking;
```

The application should be configured to connect to this database using the settings in `application.properties`.

### Configure Database Connection

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bus_booking
spring.datasource.username=root
spring.datasource.password=root
```

**Security:** Do not upload actual database passwords or other secrets to GitHub.

## 5. How to Run the Project Locally

1. Install JDK 17 or later and MySQL.
2. Clone the GitHub repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

3. Open Eclipse or Spring Tools.
4. Select **File → Import → Maven → Existing Maven Projects**.
5. Select the cloned project folder and click Finish.
6. Configure the MySQL database connection.
7. Make sure MySQL is running.
8. Locate the main Spring Boot application class.
9. Right-click and select **Run As → Spring Boot App**.
10. Open the application in your browser:

```text
http://localhost:8080
```

## 6. Built-in Booking Rules and Validations

- Users can search for buses using journey details.
- Users can select available seats.
- Booking information is stored in the MySQL database.
- The system validates required booking details.
- The total booking amount is calculated based on the selected seats and applicable ticket price.
- Already-booked seats should not be available for another booking.
- Users can view, update or cancel their bookings.

*Note: Confirm the exact seat limits, fare rules and validation behaviour against your project source code.*

## 7. REST API Endpoints

The application provides backend operations for bus and booking management.

| Operation | HTTP Method | Purpose |
|---|---|---|
| Add booking | POST | Create a new booking |
| Display bookings | GET | View all bookings |
| Get booking by ID | GET | View a particular booking |
| Update booking | PUT | Modify booking details |
| Cancel booking | DELETE | Cancel a booking |
| Search buses | GET | Find buses using journey details |

*Note: Replace these operation descriptions with the exact endpoint paths and HTTP status codes from your controllers.*

## 8. Live Demo

**Deployed Application:** https://bus-booking-management.onrender.com/

**GitHub Repository:**  


## 9. Screenshots


### 1. Home Page
 <img width="1905" height="912" alt="home-page" src="https://github.com/user-attachments/assets/c81f69f8-80c2-4d33-8bd7-5b3e48da3c61" />

### 2. Bus Search Page
<img width="1897" height="456" alt="bus-search" src="https://github.com/user-attachments/assets/49f1b6da-7d26-422c-aa16-90f373a91edb" />

### 3. Available Buses
<img width="1917" height="912" alt="available-buses" src="https://github.com/user-attachments/assets/f47d5647-b4de-476d-96a8-7dc411c6cd0e" />

### 4. Seat Selection
<img width="1906" height="920" alt="seat-selection" src="https://github.com/user-attachments/assets/0424038f-fb94-4f4b-8270-cc33e2c6e19c" />

### 5. Ticket Booking
<img width="800" height="340" alt="ticket-booking" src="https://github.com/user-attachments/assets/2a9004b2-c3ba-4039-b70d-43d66af9a3b0" />

### 6. Booking Reports
<img width="1897" height="905" alt="booking-reports" src="https://github.com/user-attachments/assets/3496923f-a6ad-4e9b-8eda-43229709209b" />


## 10. Project Resources

- **Frontend files:** HTML, CSS, JavaScript and Bootstrap resources.
- **Backend files:** Java and Spring Boot source code.
- **Database configuration:** `src/main/resources/application.properties`
- **Maven configuration:** `pom.xml`
- **Screenshots:** `screenshots/`

## 11. Author Details

**Name:** ADITYA B HARAKUNI

**USN / Roll Number:** 4AL24CS012

---

**Bus Booking System | Academic Project*
