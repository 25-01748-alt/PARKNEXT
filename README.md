# 🚗 PARKNEXT
### Intelligent Parking Slot Reservation System

<p align="center">
  <strong>A Java-Based Parking Slot Reservation and Management System</strong>
</p>

## **📌 PROJECT DESCRIPTION**

PARKNEXT is a Java-based application designed to manage parking slot availability and reservations in small school or private parking areas. The system allows users to register their personal and vehicle information, check available parking slots, and reserve parking spaces.

It also provides an administrator interface where authorized staff can manage parking slots, monitor reservations, record vehicle check-ins and check-outs, search parking records, and view parking summaries.

## **🎯 PROBLEM BEING ADDRESSED**

The project addresses the following problems:

- Difficulty managing parking spaces manually.
- Time wasted looking for available parking slots.
- Drivers accidentally using reserved parking spaces.
- Duplicate reservations for the same parking slot.
- Difficulty monitoring parking slot statuses and vehicle records.
- Lack of an organized system for managing parking transactions.

## **🎯 PROJECT OBJECTIVES**

- Develop an organized parking slot reservation system.
- Allow users to register their personal and vehicle information.
- Display available, reserved, and occupied parking slots.
- Allow users to reserve and cancel available parking slots.
- Prevent duplicate reservations.
- Record vehicle check-in and check-out transactions.
- Allow administrators to search parking records and view parking summaries.

## **👥 TARGET USERS**

| **USER** | **DESCRIPTION** |
|---|---|
| Drivers / Users | Register personal and vehicle information, view available parking slots, reserve spaces, and check reservation details. |
| Parking Administrators | Manage parking slots, monitor reservations, handle vehicle check-ins and check-outs, search records, and view parking summaries. |

## **⚙️ MAIN FEATURES**

| **FEATURE** | **DESCRIPTION** |
|---|---|
| User and Vehicle Registration | Records the user's name, contact details, vehicle type, plate number, and vehicle brand. |
| Parking Slot Availability | Displays parking slots and their current statuses: Available, Reserved, or Occupied. |
| Parking Reservation | Allows users to select and reserve an available parking slot. |
| Reservation Cancellation | Allows users to cancel active reservations when permitted by the system. |
| Double-Reservation Prevention | Prevents multiple active reservations from being assigned to the same parking slot. |
| Vehicle Check-In | Allows administrators to record vehicle arrivals. |
| Vehicle Check-Out | Allows administrators to record vehicle departures. |
| Parking Slot Management | Allows administrators to add and remove parking slots. |
| Search Parking Records | Allows administrators to search using a reservation ID, plate number, or user's name. |
| Parking History and Summary | Displays parking transactions and summaries of slot and reservation statuses. |

## **🧰 TECHNOLOGIES USED**

- Java
- Java Development Kit (JDK 17 or later)
- Git and GitHub

## **👨‍💻 TEAM MEMBERS AND ROLES**

| **TEAM MEMBER** | **ASSIGNED TASKS** |
|---|---|
| **DE TORRES, SAMUEL GREGORIO R.** | Responsible for coordinating the team, monitoring project deadlines, leading the development of the system, and overseeing the overall progress of the project. |
| **LACERNA, JAFF SYMON L.** | Responsible for developing the User and Vehicle classes and implementing user registration and vehicle information handling. |
| **ROSALES, JAVIE ANDREW F.** | Responsible for developing the Parking Slot and Reservation classes and implementing slot availability, reservation, cancellation, and double-reservation prevention. |

---

## **🧩 OOP CONCEPTS DEMONSTRATED**

| **OOP CONCEPT** | **APPLICATION IN PARKNEXT** |
|---|---|
| Classes and Objects | Uses classes such as PARKNEXT, Vehicle, Car, Motorcycle, ParkingSlot, Reservation, and ParkingManager to represent the main components of the system. Objects are created from these classes to manage vehicle information, parking slots, and reservations. |
| Methods | Performs specific system functions such as registerVehicle(), viewSlots(), reserveSlot(), cancelReservation(), checkIn(), checkOut(), and searchVehicle(). |
| Encapsulation | Keeps important information, such as user details, vehicle information, parking slot status, and reservation records, private. Getters and setters are used to access and modify these attributes in a controlled manner. |
| Inheritance | Uses Vehicle as a parent class, while Car and Motorcycle inherit its common properties and behaviors. |
| Polymorphism | Uses the showType() method to display different vehicle types depending on the object that calls the method. |
| Abstraction | Uses an abstract Vehicle class to define common vehicle information and behaviors that can be implemented by its subclasses. |
| Exception Handling | Uses try-catch blocks and custom exceptions to handle invalid inputs, missing information, and possible system errors. |
| Arrays/Data Handling | Uses arrays and lists to organize parking slots, registered users, vehicles, and reservation records. |

## **🚀 INSTRUCTIONS FOR RUNNING THE PROGRAM**

1. Clone or download the PARKNEXT repository.
2. Install Java Development Kit (JDK 17 or later).
3. Open the project folder in VS Code.
4. Make sure Java is properly installed and configured.
5. Open the terminal inside the project folder.
6. Compile the Java source file:

   ```bash
   javac PARKNEXT.java
   ```

7. Run the program:

   ```bash
   java PARKNEXT
   ```

8. The PARKNEXT application window should appear.
9. Select either Administrator or User / Driver mode to start using the system.


## 🖼️ SAMPLE SCREENSHOTS

### USER / DRIVER INTERFACE

![User / Driver Registration](./screenshots/user-driver-registration.png)

### PARKING SLOT AVAILABILITY

![Parking slot availability](./screenshots/Parking-slot-availability.png)

### PARKING RESERVATION

![Parking reservation](./screenshots/Parking-reservation.png)

### ADMINISTRATOR DASHBOARD

![Administrator](./screenshots/Administrator.png)

### PARKING HISTORY AND SUMMARY

![Parking summary](./screenshots/Parking-summarry.png)


## **⚠️ KNOWN LIMITATIONS**

- The system is mainly designed for small school or private parking areas.
- Parking slot statuses depend on the information recorded in the system.
- Vehicle check-in and check-out must be recorded by an authorized administrator.
- The system does not automatically detect the physical presence of vehicles.
- The system requires a computer with Java installed.

## **🔮 FUTURE IMPROVEMENTS**

- Add database integration for permanent storage of records.
- Add user login and account authentication.
- Implement QR code scanning for faster vehicle check-in and check-out.
- Add automatic parking slot status updates.
- Generate printable parking reports.
- Improve the graphical user interface.
- Add notifications for reservation confirmations and cancellations.

## **🏆 PROJECT CONTRIBUTORS**

**PARKNEXT – TEAM PROJECT**

1. De Torres, Samuel Gregorio R.
2. Lacerna, Jaff Symon L.
3. Rosales, Javie Andrew F.

**COURSE:** OOP101 – Object-Oriented Programming

**SECTION:** BSIT-2112

**INSTITUTION:** Batangas State University - The National Engineering University

---

## **🤝 GITHUB CONTRIBUTION**

| **TEAM MEMBER** | **CONTRIBUTION** |
|---|---|
| **De Torres, Samuel Gregorio R.** | Team coordination, project leadership, deadline monitoring, and system development. |
| **Lacerna, Jaff Symon L.** | Development of User and Vehicle classes, registration, and vehicle information management. |
| **Rosales, Javie Andrew F.** | Development of Parking Slot and Reservation classes, slot availability, reservation management, and double-reservation prevention. |

<h1 align="center">🚗 PARKNEXT</h1>

<p align="center">
  <strong>SMARTER PARKING. EASIER RESERVATIONS. BETTER MANAGEMENT.</strong>
  <br><br>
  <em>Making Parking Slot Reservation Simple, Organized, and Efficient.</em>
  <br><br>
  <strong>DEVELOPED BY ERROR 404 – TEAM PROJECT</strong>
  <br>
  <strong>OOP101 | OBJECT-ORIENTED PROGRAMMING</strong>
</p>
Contributor: 25-03442-rgb