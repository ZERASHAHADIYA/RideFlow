# RideFlow - Sequence Diagrams

## 1. User Registration Sequence

```mermaid
sequenceDiagram
    participant U as User
    participant C as HomeController
    participant S as UserService
    participant R as UserRepository
    participant DB as Database

    U->>C: GET /register
    C->>U: register.html form
    U->>C: POST /register (user data)
    C->>S: registerUser(user)
    S->>S: encodePassword(password)
    S->>R: save(user)
    R->>DB: INSERT user
    DB-->>R: user saved
    R-->>S: saved user
    S-->>C: registered user
    C-->>U: redirect to login
```

## 2. User Login Sequence

```mermaid
sequenceDiagram
    participant U as User
    participant C as HomeController
    participant S as UserService
    participant R as UserRepository
    participant DB as Database
    participant Session as HttpSession

    U->>C: GET /login
    C->>U: login.html form
    U->>C: POST /login (email, password)
    C->>S: authenticateUser(email, password)
    S->>R: findByEmail(email)
    R->>DB: SELECT user WHERE email
    DB-->>R: user data
    R-->>S: user object
    S->>S: validatePassword(password)
    alt Valid credentials
        S-->>C: authenticated user
        C->>Session: setAttribute("user", user)
        C-->>U: redirect to dashboard
    else Invalid credentials
        S-->>C: authentication failed
        C-->>U: login.html with error
    end
```

## 3. Book New Ride Sequence

```mermaid
sequenceDiagram
    participant U as User
    participant BC as BookingController
    participant BS as BookingService
    participant BR as BookingRepository
    participant UR as UserRepository
    participant DB as Database

    U->>BC: GET /booking/new
    BC->>U: new.html booking form
    U->>BC: POST /booking/create (booking data)
    BC->>BS: createBooking(booking)
    BS->>BS: calculateFare(distance)
    BS->>UR: findByRole(DRIVER)
    UR->>DB: SELECT users WHERE role='DRIVER'
    DB-->>UR: available drivers
    UR-->>BS: driver list
    BS->>BS: assignDriver(booking)
    BS->>BR: save(booking)
    BR->>DB: INSERT booking
    DB-->>BR: booking saved
    BR-->>BS: saved booking
    BS-->>BC: created booking
    BC-->>U: redirect to history with success
```

## 4. Driver Accept Ride Sequence

```mermaid
sequenceDiagram
    participant D as Driver
    participant BC as BookingController
    participant BS as BookingService
    participant BR as BookingRepository
    participant DB as Database

    D->>BC: GET /booking/pending
    BC->>BS: getPendingBookings()
    BS->>BR: findByStatus(PENDING)
    BR->>DB: SELECT bookings WHERE status='PENDING'
    DB-->>BR: pending bookings
    BR-->>BS: booking list
    BS-->>BC: pending bookings
    BC->>D: pending.html with bookings
    D->>BC: POST /booking/accept/{id}
    BC->>BS: acceptBooking(id, driver)
    BS->>BR: findById(id)
    BR->>DB: SELECT booking WHERE id
    DB-->>BR: booking data
    BR-->>BS: booking object
    BS->>BS: setDriver(driver)
    BS->>BS: setStatus(ACCEPTED)
    BS->>BR: save(booking)
    BR->>DB: UPDATE booking
    DB-->>BR: booking updated
    BR-->>BS: updated booking
    BS-->>BC: accepted booking
    BC-->>D: redirect to pending with success
```

## 5. Submit Feedback Sequence

```mermaid
sequenceDiagram
    participant U as User
    participant FC as FeedbackController
    participant FS as FeedbackService
    participant FR as FeedbackRepository
    participant BR as BookingRepository
    participant DB as Database

    U->>FC: GET /feedback/new/{bookingId}
    FC->>BR: findById(bookingId)
    BR->>DB: SELECT booking WHERE id
    DB-->>BR: booking data
    BR-->>FC: booking object
    FC->>U: new.html feedback form
    U->>FC: POST /feedback/submit (feedback data)
    FC->>FS: submitFeedback(feedback)
    FS->>BR: findById(bookingId)
    BR->>DB: SELECT booking WHERE id
    DB-->>BR: booking data
    BR-->>FS: booking object
    FS->>FS: setBooking(booking)
    FS->>FR: save(feedback)
    FR->>DB: INSERT feedback
    DB-->>FR: feedback saved
    FR-->>FS: saved feedback
    FS-->>FC: submitted feedback
    FC-->>U: redirect to history with success
```

## 6. Admin View Analytics Sequence

```mermaid
sequenceDiagram
    participant A as Admin
    participant FC as FeedbackController
    participant FS as FeedbackService
    participant FR as FeedbackRepository
    participant DB as Database

    A->>FC: GET /feedback/all
    FC->>FS: getAllFeedback()
    FS->>FR: findAll()
    FR->>DB: SELECT * FROM feedback
    DB-->>FR: all feedback data
    FR-->>FS: feedback list
    FS->>FS: calculateAverageRating()
    FS-->>FC: feedback with analytics
    FC->>A: all.html with feedback data
```

## 7. Complete Ride Sequence

```mermaid
sequenceDiagram
    participant D as Driver
    participant BC as BookingController
    participant BS as BookingService
    participant BR as BookingRepository
    participant DB as Database

    D->>BC: POST /booking/complete/{id}
    BC->>BS: completeBooking(id)
    BS->>BR: findById(id)
    BR->>DB: SELECT booking WHERE id
    DB-->>BR: booking data
    BR-->>BS: booking object
    BS->>BS: setStatus(COMPLETED)
    BS->>BS: setCompletionTime(now)
    BS->>BR: save(booking)
    BR->>DB: UPDATE booking SET status='COMPLETED'
    DB-->>BR: booking updated
    BR-->>BS: completed booking
    BS-->>BC: booking completed
    BC-->>D: redirect with success message
```

## Key Interaction Patterns

### **Authentication Flow**
- User registration with password encoding
- Login validation with session management
- Role-based access control

### **Booking Workflow**
- Fare calculation based on distance
- Automatic driver assignment
- Status tracking (PENDING → ACCEPTED → COMPLETED)

### **Feedback System**
- Post-ride feedback collection
- Rating aggregation for analytics
- Admin monitoring capabilities

### **Data Persistence**
- Repository pattern for data access
- JPA entity relationships
- Transaction management