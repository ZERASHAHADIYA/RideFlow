# Cab Booking System

A comprehensive Spring Boot web application for cab booking with role-based authentication, real-time tracking, and feedback management.

## Features

### Core Use Cases
- **Login & Authentication**: Role-based access for users, drivers, and admins
- **Cab Booking**: Users can book rides by selecting pickup and drop locations
- **Fare Calculation**: Dynamic fare calculation based on distance and time
- **Ride Tracking**: Real-time tracking capabilities for users and drivers
- **Trip History**: Complete history of past rides, payments, and feedback

### System Modules
- **User Management Module**: Handles authentication, registration, and profile management
- **Booking Module**: Processes ride requests and assigns available drivers
- **Fare Calculation Module**: Computes distance-based and time-based fares automatically
- **Tracking Module**: Manages GPS-based real-time cab and driver tracking
- **Feedback Module**: Collects ride feedback and service ratings from users

## Technology Stack

- **Backend**: Spring Boot 3.2.0, Spring Data JPA, Spring Security
- **Frontend**: Thymeleaf, HTML5, CSS3, JavaScript
- **Database**: MySQL 8.0
- **Build Tool**: Maven
- **Java Version**: 17

## Project Structure

```
src/
├── main/
│   ├── java/com/cabbooking/
│   │   ├── entity/          # JPA entities
│   │   ├── repository/      # Data access layer
│   │   ├── service/         # Business logic layer
│   │   ├── controller/      # Web controllers
│   │   └── config/          # Configuration classes
│   └── resources/
│       ├── templates/       # Thymeleaf templates
│       ├── static/          # CSS, JS, images
│       └── application.properties
```

## Setup Instructions

### Prerequisites
- Java 17 or higher
- MySQL 8.0
- Maven 3.6+

### Database Setup
1. Create a MySQL database named `cab_booking_db`
2. Update database credentials in `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/cab_booking_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### Running the Application
1. Clone the repository
2. Navigate to project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Access the application at `http://localhost:8080`

## User Roles

### User (Customer)
- Register and login
- Book new rides
- View ride history
- Provide feedback and ratings

### Driver
- Register as driver
- View and accept pending ride requests
- Manage assigned rides
- View ride history

### Admin
- View all system feedback
- Monitor system operations
- Access comprehensive reports

## Key Features

### Responsive Design
- Mobile-friendly interface
- Clean and intuitive navigation
- Modern CSS styling with gradients and animations

### Fare Calculation
- Base fare: ₹50
- Per kilometer rate: ₹15
- Real-time fare estimation
- Transparent pricing model

### Security
- Role-based access control
- Session management
- Input validation
- Secure authentication

### User Experience
- Interactive star rating system
- Real-time fare calculation
- Status tracking for rides
- Easy navigation between modules

## API Endpoints

### Authentication
- `GET /` - Home page
- `GET /login` - Login page
- `POST /login` - Process login
- `GET /register` - Registration page
- `POST /register` - Process registration
- `GET /logout` - Logout

### Booking Management
- `GET /booking/new` - New booking form
- `POST /booking/create` - Create booking
- `GET /booking/history` - User's ride history
- `GET /booking/pending` - Pending rides (drivers)
- `POST /booking/accept/{id}` - Accept ride (drivers)

### Feedback System
- `GET /feedback/new/{bookingId}` - Feedback form
- `POST /feedback/submit` - Submit feedback
- `GET /feedback/all` - All feedback (admin)

## Database Schema

### Users Table
- id, name, email, password, phone, role

### Bookings Table
- id, user_id, driver_id, pickup_location, drop_location, fare, distance, booking_time, completion_time, status

### Feedback Table
- id, booking_id, rating, comment, feedback_time

## Future Enhancements

- Real-time GPS tracking integration
- Payment gateway integration
- Push notifications
- Advanced reporting and analytics
- Mobile application
- Driver location tracking
- Route optimization

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.