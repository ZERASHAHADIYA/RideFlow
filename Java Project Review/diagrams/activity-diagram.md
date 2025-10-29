# RideFlow - Activity Diagrams

## 1. User Registration Activity Diagram

```mermaid
flowchart TD
    A[Start] --> B[Access Registration Page]
    B --> C[Fill Registration Form]
    C --> D{Valid Input?}
    D -->|No| E[Show Validation Errors]
    E --> C
    D -->|Yes| F[Submit Form]
    F --> G[Encode Password]
    G --> H[Save User to Database]
    H --> I{Save Successful?}
    I -->|No| J[Show Error Message]
    J --> C
    I -->|Yes| K[Redirect to Login]
    K --> L[End]

    style A fill:#e8f5e8
    style L fill:#ffe8e8
    style D fill:#fff3cd
    style I fill:#fff3cd
```

## 2. Booking Process Activity Diagram

```mermaid
flowchart TD
    A[Start Booking] --> B[User Logs In]
    B --> C[Access New Booking Page]
    C --> D[Enter Pickup Location]
    D --> E[Enter Drop Location]
    E --> F[Enter Distance]
    F --> G[Calculate Fare Automatically]
    G --> H{Confirm Booking?}
    H -->|No| I[Modify Details]
    I --> D
    H -->|Yes| J[Submit Booking]
    J --> K[Find Available Driver]
    K --> L{Driver Available?}
    L -->|No| M[Show No Driver Message]
    M --> N[End]
    L -->|Yes| O[Assign Driver]
    O --> P[Set Status to PENDING]
    P --> Q[Save Booking]
    Q --> R[Notify Driver]
    R --> S[Show Booking Confirmation]
    S --> T[End]

    style A fill:#e8f5e8
    style T fill:#ffe8e8
    style N fill:#ffe8e8
    style H fill:#fff3cd
    style L fill:#fff3cd
```

## 3. Driver Accept Ride Activity Diagram

```mermaid
flowchart TD
    A[Driver Logs In] --> B[View Pending Rides]
    B --> C{Any Pending Rides?}
    C -->|No| D[Show No Rides Message]
    D --> E[Wait for New Rides]
    E --> B
    C -->|Yes| F[Display Ride List]
    F --> G[Select Ride to Accept]
    G --> H[View Ride Details]
    H --> I{Accept Ride?}
    I -->|No| F
    I -->|Yes| J[Update Booking Status]
    J --> K[Set Driver Assignment]
    K --> L[Change Status to ACCEPTED]
    L --> M[Save Changes]
    M --> N[Notify Customer]
    N --> O[Start Navigation]
    O --> P[Complete Ride]
    P --> Q[Update Status to COMPLETED]
    Q --> R[End]

    style A fill:#e8f5e8
    style R fill:#ffe8e8
    style C fill:#fff3cd
    style I fill:#fff3cd
```

## 4. Feedback Submission Activity Diagram

```mermaid
flowchart TD
    A[Ride Completed] --> B[User Receives Feedback Prompt]
    B --> C{Submit Feedback?}
    C -->|No| D[Skip Feedback]
    D --> E[End]
    C -->|Yes| F[Access Feedback Form]
    F --> G[Select Star Rating]
    G --> H[Enter Comments]
    H --> I{Valid Rating?}
    I -->|No| J[Show Rating Required]
    J --> G
    I -->|Yes| K[Submit Feedback]
    K --> L[Save to Database]
    L --> M[Update Analytics]
    M --> N[Show Thank You Message]
    N --> O[End]

    style A fill:#e8f5e8
    style E fill:#ffe8e8
    style O fill:#ffe8e8
    style C fill:#fff3cd
    style I fill:#fff3cd
```

## 5. Admin Analytics Activity Diagram

```mermaid
flowchart TD
    A[Admin Logs In] --> B[Access Analytics Dashboard]
    B --> C[View All Feedback]
    C --> D[Load Feedback Data]
    D --> E[Calculate Average Rating]
    E --> F[Generate Statistics]
    F --> G[Display Feedback List]
    G --> H{Filter Data?}
    H -->|Yes| I[Apply Filters]
    I --> J[Update Display]
    J --> G
    H -->|No| K{Export Data?}
    K -->|Yes| L[Generate Report]
    L --> M[Download Report]
    M --> N[End]
    K -->|No| N

    style A fill:#e8f5e8
    style N fill:#ffe8e8
    style H fill:#fff3cd
    style K fill:#fff3cd
```

## 6. Complete Ride Workflow Activity Diagram

```mermaid
flowchart TD
    A[Ride in Progress] --> B[Driver Arrives at Destination]
    B --> C[Customer Confirms Arrival]
    C --> D[Driver Marks Ride Complete]
    D --> E[Update Booking Status]
    E --> F[Calculate Final Fare]
    F --> G[Process Payment]
    G --> H{Payment Successful?}
    H -->|No| I[Handle Payment Error]
    I --> G
    H -->|Yes| J[Send Receipt]
    J --> K[Trigger Feedback Request]
    K --> L[Update Driver Availability]
    L --> M[Log Trip History]
    M --> N[End]

    style A fill:#e8f5e8
    style N fill:#ffe8e8
    style H fill:#fff3cd
```

## 7. System Authentication Activity Diagram

```mermaid
flowchart TD
    A[User Access System] --> B[Enter Credentials]
    B --> C[Submit Login Form]
    C --> D{Valid Email Format?}
    D -->|No| E[Show Format Error]
    E --> B
    D -->|Yes| F[Check User in Database]
    F --> G{User Exists?}
    G -->|No| H[Show User Not Found]
    H --> B
    G -->|Yes| I[Verify Password]
    I --> J{Password Correct?}
    J -->|No| K[Show Invalid Password]
    K --> B
    J -->|Yes| L[Create Session]
    L --> M[Check User Role]
    M --> N{Role Type?}
    N -->|USER| O[Redirect to User Dashboard]
    N -->|DRIVER| P[Redirect to Driver Dashboard]
    N -->|ADMIN| Q[Redirect to Admin Dashboard]
    O --> R[End]
    P --> R
    Q --> R

    style A fill:#e8f5e8
    style R fill:#ffe8e8
    style D fill:#fff3cd
    style G fill:#fff3cd
    style J fill:#fff3cd
    style N fill:#fff3cd
```

## Key Activity Patterns

### **User Interactions**
- Form validation with error handling
- Multi-step processes with confirmation
- Role-based workflow routing

### **System Processes**
- Automatic calculations and assignments
- Status tracking and updates
- Data persistence and validation

### **Error Handling**
- Input validation loops
- Graceful error recovery
- User-friendly error messages

### **Business Logic**
- Fare calculation automation
- Driver assignment algorithms
- Feedback aggregation processes