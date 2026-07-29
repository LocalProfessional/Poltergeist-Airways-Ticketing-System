# Poltergeist Airways Ticketing System

This is a Java console application that simulates purchasing airline tickets, selecting paid options, assigning seats, and tracking flight capacity. It was developed as an object-oriented programming project for Computer Science 2 using only the Java standard library.

## Features

- Book tickets in Steerage, Coach, Business, Premium, First, and Captain classes
- Calculates base fares, mandatory fees, and optional upgrades
- Enforces passenger-class seating rules and prevents duplicate seat assignments
- Tracks remaining Steerage and Coach capacity
- Displays a color-coded ASCII seat map with occupied seats marked
- Validates menu selections, seat codes, and yes-or-no responses
- Prints an itemized receipt for each successful booking

## Ticket Rules

Every ticket includes $3,000 in mandatory fees. Each selected option adds $100 to the final price.

| Passenger class | Base fare | Seating |
| --- | ---: | ---                      |
| Steerage | $5 | Standing section with a capacity of 493 |
| Coach | $10 | Standing section with a capacity of 200 |
| Business | $20 | Middle seats in rows B and E |
| Premium | $30 | Window and aisle seats; middle seats are available for an additional fee |
| First | $50 | One dedicated First-class seat |
| Captain | $70 | One dedicated Captain-class seat |

The aircraft supports 737 passengers in total: 693 standing passengers, 42 Business/Premium seats, one First-class seat, and one Captain-class seat.

## Design

The app uses inheritance to represent each passenger class and composition to keep the booking workflow and seat inventory separate.

```mermaid
classDiagram
    Ticket <|-- SteerageTicket
    Ticket <|-- CoachTicket
    Ticket <|-- BusinessTicket
    Ticket <|-- PremiumTicket
    Ticket <|-- FirstTicket
    Ticket <|-- CaptainTicket
    BookingSystem --> Ticket
    BookingSystem --> SeatMap
    SeatMap --> Ticket
```

- `Ticket` is the abstract base class for shared pricing, options, and seat info.
- The six ticket subclasses define passenger-specific fares and available upgrades.
- `BookingSystem` controls the menu, booking workflow, input validation, and receipts.
- `SeatMap` renders the cabin, validates seat categories, and checks availability.
- `Main` is the application entry point.

## Requirements

- JDK 11 or later
- A terminal with ANSI escape-sequence support is recommended for colors and screen clearing

No third-party libraries are required.

## Build and Run

From the repository root on macOS or Linux:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

The project can also be opened directly in Visual Studio Code with the Extension Pack for Java and run from `src/Main.java`.