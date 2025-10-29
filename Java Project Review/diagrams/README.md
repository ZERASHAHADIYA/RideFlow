# RideFlow - UML Diagrams Documentation

This directory contains comprehensive UML diagrams for the RideFlow cab booking system.

## 📊 Available Diagrams

### 1. **Use Case Diagram** (`use-case-diagram.md`)
- **Purpose**: Shows system functionality from user perspective
- **Actors**: User/Customer, Driver, Admin, System
- **Key Use Cases**: 
  - Authentication (Register, Login, Logout)
  - Booking Management (Book Ride, View History, Cancel)
  - Driver Operations (Accept Rides, Complete Rides)
  - Feedback System (Submit Feedback, Rate Driver)
  - Admin Functions (Monitor System, View Analytics)

### 2. **Class Diagram** (`class-diagram.md`)
- **Purpose**: Illustrates system structure and relationships
- **Key Components**:
  - **Entities**: User, Booking, Feedback
  - **Repositories**: UserRepository, BookingRepository, FeedbackRepository
  - **Services**: UserService, BookingService, FeedbackService
  - **Controllers**: HomeController, BookingController, FeedbackController
  - **Configuration**: SecurityConfig, DataInitializer

### 3. **Sequence Diagrams** (`sequence-diagram.md`)
- **Purpose**: Shows interaction flow between system components
- **Key Sequences**:
  - User Registration Process
  - User Login Authentication
  - Booking Creation Workflow
  - Driver Accept Ride Process
  - Feedback Submission Flow
  - Admin Analytics Access
  - Ride Completion Process

### 4. **Activity Diagrams** (`activity-diagram.md`)
- **Purpose**: Depicts business process workflows
- **Key Activities**:
  - User Registration Workflow
  - Complete Booking Process
  - Driver Ride Acceptance
  - Feedback Submission Process
  - Admin Analytics Generation
  - Ride Completion Workflow
  - System Authentication Process

## 🎯 Diagram Usage

### **For Developers**
- **Class Diagram**: Understand system architecture and relationships
- **Sequence Diagrams**: Follow interaction patterns for implementation
- **Activity Diagrams**: Understand business logic flow

### **For Stakeholders**
- **Use Case Diagram**: Overview of system capabilities
- **Activity Diagrams**: Business process understanding

### **For Documentation**
- All diagrams serve as comprehensive system documentation
- Visual representation of system design and functionality

## 🛠 Viewing Diagrams

### **Mermaid Support**
All diagrams are created using Mermaid syntax and can be viewed in:
- **GitHub**: Native Mermaid rendering
- **VS Code**: Mermaid Preview extension
- **Online**: Mermaid Live Editor (https://mermaid.live)
- **Documentation Tools**: GitBook, Notion, etc.

### **Export Options**
Diagrams can be exported as:
- PNG/SVG images
- PDF documents
- HTML files

## 📋 System Overview

### **Architecture Pattern**
- **MVC Pattern**: Model-View-Controller architecture
- **Repository Pattern**: Data access abstraction
- **Service Layer**: Business logic separation
- **Dependency Injection**: Spring Framework IoC

### **Key Relationships**
- **User ↔ Booking**: One-to-Many (user can have multiple bookings)
- **Booking ↔ Feedback**: One-to-One (each booking can have one feedback)
- **User Roles**: USER, DRIVER, ADMIN with different capabilities
- **Booking Status**: PENDING → ACCEPTED → COMPLETED workflow

### **Technology Stack**
- **Backend**: Spring Boot, Spring Data JPA, Spring Security
- **Frontend**: Thymeleaf, HTML5, CSS3, JavaScript
- **Database**: MySQL with JPA entities
- **Build Tool**: Maven

## 🔄 Workflow Summary

1. **User Registration** → Account creation with role selection
2. **Authentication** → Login with role-based dashboard access
3. **Booking Process** → Ride request with automatic fare calculation
4. **Driver Assignment** → Available driver accepts ride request
5. **Ride Execution** → Status tracking from pending to completed
6. **Feedback Collection** → Post-ride rating and comments
7. **Analytics** → Admin monitoring and system insights

## 📈 Future Enhancements

The diagrams can be extended to include:
- Real-time GPS tracking workflows
- Payment processing sequences
- Notification system interactions
- Advanced analytics and reporting
- Mobile application interfaces