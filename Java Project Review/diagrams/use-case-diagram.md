# RideFlow - Use Case Diagram

```mermaid
graph TB
    %% Actors
    User[👤 User/Customer]
    Driver[🚗 Driver]
    Admin[👨💼 Admin]
    System[🖥️ System]

    %% Use Cases
    subgraph "Authentication System"
        UC1[Register Account]
        UC2[Login]
        UC3[Logout]
    end

    subgraph "Booking Management"
        UC4[Book New Ride]
        UC5[View Ride History]
        UC6[Cancel Booking]
        UC7[Calculate Fare]
    end

    subgraph "Driver Operations"
        UC8[View Pending Rides]
        UC9[Accept Ride Request]
        UC10[Complete Ride]
        UC11[Update Location]
    end

    subgraph "Feedback System"
        UC12[Submit Feedback]
        UC13[Rate Driver]
        UC14[View All Feedback]
    end

    subgraph "Admin Functions"
        UC15[Monitor System]
        UC16[Manage Users]
        UC17[Generate Reports]
        UC18[View Analytics]
    end

    %% User Relationships
    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6
    User --> UC12
    User --> UC13

    %% Driver Relationships
    Driver --> UC1
    Driver --> UC2
    Driver --> UC3
    Driver --> UC8
    Driver --> UC9
    Driver --> UC10
    Driver --> UC11
    Driver --> UC5

    %% Admin Relationships
    Admin --> UC2
    Admin --> UC3
    Admin --> UC14
    Admin --> UC15
    Admin --> UC16
    Admin --> UC17
    Admin --> UC18

    %% System Relationships
    System --> UC7
    System --> UC11

    %% Include Relationships
    UC4 -.->|includes| UC7
    UC9 -.->|includes| UC7
    UC10 -.->|includes| UC12

    %% Extend Relationships
    UC6 -.->|extends| UC4
    UC13 -.->|extends| UC12

    classDef actor fill:#e1f5fe
    classDef usecase fill:#f3e5f5
    classDef system fill:#fff3e0

    class User,Driver,Admin actor
    class UC1,UC2,UC3,UC4,UC5,UC6,UC7,UC8,UC9,UC10,UC11,UC12,UC13,UC14,UC15,UC16,UC17,UC18 usecase
    class System system
```

## Use Case Descriptions

### **User/Customer Use Cases**
- **Register Account**: Create new user account with role selection
- **Login/Logout**: Authenticate and manage sessions
- **Book New Ride**: Request cab service with pickup/drop locations
- **View Ride History**: Access past booking records
- **Cancel Booking**: Cancel pending ride requests
- **Submit Feedback**: Provide ride experience feedback
- **Rate Driver**: Give star ratings for completed rides

### **Driver Use Cases**
- **View Pending Rides**: See available ride requests
- **Accept Ride Request**: Accept customer booking
- **Complete Ride**: Mark ride as finished
- **Update Location**: Real-time location tracking

### **Admin Use Cases**
- **Monitor System**: Oversee platform operations
- **Manage Users**: Handle user accounts and roles
- **View All Feedback**: Access customer feedback data
- **Generate Reports**: Create system analytics
- **View Analytics**: Monitor performance metrics

### **System Use Cases**
- **Calculate Fare**: Automatic fare computation
- **Update Location**: GPS tracking integration