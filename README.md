# Java RMI – Car Rental Management System

## Project Overview

This project consists of a distributed car rental management system developed using **Java RMI (Remote Method Invocation)**.

It allows multiple clients to interact with a remote server to manage car rentals, returns, breakdown reports, and vehicle repairs.

The project includes two implementations:
- **Monothread Version:** A basic implementation of the car rental system.
- **Multithread Version:** An enhanced implementation supporting concurrent operations and synchronization between clients and mechanics.

## Technologies Used

- Java
- Java RMI
- Object-Oriented Programming (OOP)
- Multithreading and Synchronization
- Git and GitHub

## Project Structure

```text
AgenceLocationRMI/
│
├── AgenceLocationRMI/
│   └── src/
│       ├── client/
│       ├── common/
│       ├── exceptions/
│       └── serveur/
│
├── AgenceLocationRMI_Multithread/
│   └── src/
│       ├── client/
│       ├── common/
│       ├── exceptions/
│       └── serveur/
│
├── MP_DAR.docx
└── README.md
```

## Main Features

### 1. Car Management
- Display available cars.
- Rent a car.
- Return a rented car.

### 2. Breakdown and Repair Management
- Report a vehicle breakdown.
- Deposit a broken vehicle in the garage.
- Start and finish vehicle repairs.
- Manage garage availability.

### 3. Multithreading Features

The multithread version introduces:
- Concurrent client requests.
- Synchronized operations.
- Thread coordination using `wait()` and `notifyAll()`.
- Waiting when the garage is occupied.
- A maximum waiting time of 10 seconds.

## How to Run the Project

### Prerequisites
- Java Development Kit (JDK 8 or later)
- A Java IDE or terminal

### Compilation

Navigate to the selected version's root directory and execute:

```bash
javac --release 8 -d bin src/common/*.java src/exceptions/*.java src/serveur/interfaces/*.java src/serveur/implementations/*.java src/serveur/*.java src/client/*.java
```

### Execution

Start the RMI server:

```bash
java -cp bin serveur.ServeurRMI
```

Then, in another terminal, run the client:

```bash
java -cp bin client.ClientLocation
```

**Note:** Run the commands separately for the Monothread or Multithread version. Start the server before launching the client.

## Testing

The project was tested to verify:
- Successful car rental and return.
- Handling unavailable vehicles.
- Breakdown and repair operations.
- Mechanic waiting and garage availability.
- Simultaneous rental requests.
- Maximum waiting time handling.

## Academic Project

**Course:** Distributed Applications and Remote Programming (DAR)

**Academic Year:** 2026–2027

**Institution:** Institut Supérieur d'Informatique (ISI Ariana)

**Team:** Ritej Brahim and Mohamed Rayen Ismail

---

*Developed as part of an academic mini-project to explore distributed systems and Java RMI.*
