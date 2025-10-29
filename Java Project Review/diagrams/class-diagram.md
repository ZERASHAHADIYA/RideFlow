# RideFlow - Class Diagram

```mermaid
classDiagram
    %% Entity Classes
    class User {
        -Long id
        -String name
        -String email
        -String password
        -String phone
        -Role role
        -LocalDateTime createdAt
        +getId() Long
        +getName() String
        +getEmail() String
        +getRole() Role
        +setName(String) void
        +setEmail(String) void
        +setPassword(String) void
    }

    class Booking {
        -Long id
        -User user
        -User driver
        -String pickupLocation
        -String dropLocation
        -Double fare
        -Double distance
        -LocalDateTime bookingTime
        -LocalDateTime completionTime
        -Status status
        +getId() Long
        +getUser() User
        +getDriver() User
        +getFare() Double
        +getStatus() Status
        +setStatus(Status) void
        +calculateFare() Double
    }

    class Feedback {
        -Long id
        -Booking booking
        -Integer rating
        -String comment
        -LocalDateTime feedbackTime
        +getId() Long
        +getBooking() Booking
        +getRating() Integer
        +getComment() String
        +setRating(Integer) void
        +setComment(String) void
    }

    %% Enum Classes
    class Role {
        <<enumeration>>
        USER
        DRIVER
        ADMIN
    }

    class Status {
        <<enumeration>>
        PENDING
        ACCEPTED
        COMPLETED
        CANCELLED
    }

    %% Repository Interfaces
    class UserRepository {
        <<interface>>
        +findByEmail(String) Optional~User~
        +findByRole(Role) List~User~
        +save(User) User
        +findById(Long) Optional~User~
    }

    class BookingRepository {
        <<interface>>
        +findByUser(User) List~Booking~
        +findByStatus(Status) List~Booking~
        +findByDriver(User) List~Booking~
        +save(Booking) Booking
        +findById(Long) Optional~Booking~
    }

    class FeedbackRepository {
        <<interface>>
        +findByBooking(Booking) Optional~Feedback~
        +findAll() List~Feedback~
        +save(Feedback) Feedback
        +findByRatingGreaterThan(Integer) List~Feedback~
    }

    %% Service Classes
    class UserService {
        -UserRepository userRepository
        -PasswordEncoder passwordEncoder
        +registerUser(User) User
        +authenticateUser(String, String) User
        +findUserByEmail(String) User
        +getAllDrivers() List~User~
        +encodePassword(String) String
    }

    class BookingService {
        -BookingRepository bookingRepository
        -UserRepository userRepository
        +createBooking(Booking) Booking
        +getUserBookings(User) List~Booking~
        +getPendingBookings() List~Booking~
        +acceptBooking(Long, User) Booking
        +completeBooking(Long) Booking
        +calculateFare(Double) Double
    }

    class FeedbackService {
        -FeedbackRepository feedbackRepository
        -BookingRepository bookingRepository
        +submitFeedback(Feedback) Feedback
        +getAllFeedback() List~Feedback~
        +getFeedbackByBooking(Long) Feedback
        +getAverageRating() Double
    }

    %% Controller Classes
    class HomeController {
        -UserService userService
        +home() String
        +login(Model) String
        +processLogin(String, String) String
        +register(Model) String
        +processRegister(User) String
        +dashboard(Model, HttpSession) String
        +logout(HttpSession) String
    }

    class BookingController {
        -BookingService bookingService
        -UserService userService
        +newBooking(Model) String
        +createBooking(Booking, HttpSession) String
        +bookingHistory(Model, HttpSession) String
        +pendingRides(Model, HttpSession) String
        +acceptRide(Long, HttpSession) String
    }

    class FeedbackController {
        -FeedbackService feedbackService
        -BookingService bookingService
        +newFeedback(Long, Model) String
        +submitFeedback(Feedback) String
        +allFeedback(Model) String
    }

    %% Configuration Classes
    class SecurityConfig {
        +passwordEncoder() PasswordEncoder
        +securityFilterChain(HttpSecurity) SecurityFilterChain
        +configure(HttpSecurity) void
    }

    class DataInitializer {
        -UserService userService
        +initializeData() void
        +createDefaultUsers() void
    }

    %% Main Application Class
    class CabBookingApplication {
        +main(String[]) void
    }

    %% Relationships
    User ||--o{ Booking : "books/drives"
    Booking ||--o| Feedback : "receives"
    User }o--|| Role : "has"
    Booking }o--|| Status : "has"

    UserService --> UserRepository : uses
    BookingService --> BookingRepository : uses
    BookingService --> UserRepository : uses
    FeedbackService --> FeedbackRepository : uses
    FeedbackService --> BookingRepository : uses

    HomeController --> UserService : uses
    BookingController --> BookingService : uses
    BookingController --> UserService : uses
    FeedbackController --> FeedbackService : uses
    FeedbackController --> BookingService : uses

    DataInitializer --> UserService : uses

    %% JPA Relationships
    User ||--o{ Booking : "user_id (FK)"
    User ||--o{ Booking : "driver_id (FK)"
    Booking ||--o| Feedback : "booking_id (FK)"
```

## Class Descriptions

### **Entity Classes**
- **User**: Represents system users (customers, drivers, admins)
- **Booking**: Represents ride booking transactions
- **Feedback**: Stores user feedback and ratings

### **Repository Layer**
- **UserRepository**: Data access for user operations
- **BookingRepository**: Data access for booking operations  
- **FeedbackRepository**: Data access for feedback operations

### **Service Layer**
- **UserService**: Business logic for user management
- **BookingService**: Business logic for booking operations
- **FeedbackService**: Business logic for feedback system

### **Controller Layer**
- **HomeController**: Handles authentication and dashboard
- **BookingController**: Manages booking operations
- **FeedbackController**: Handles feedback submissions

### **Configuration**
- **SecurityConfig**: Spring Security configuration
- **DataInitializer**: Initial data setup