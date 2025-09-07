# 📝 **LLD Interview Checklist Template**

### **1. Requirements (Clarify)**

- Functional requirements:

  - What should the system _do_? (search, book, cancel, etc.)

- Non-functional requirements:

  - Constraints (scale, concurrency, extensibility)?

- In/Out of scope:

  - Should we handle advanced cases (waitlist, priority, etc.)?

---

### **2. Core Entities (Nouns → Classes)**

- What are the main "things"?
- Example: Vehicle, Ticket, Train, Seat, ATM, Account, Book, Member.

---

### **3. Relationships Between Entities**

- **Is-A** (Inheritance): Car _is a_ Vehicle.
- **Has-A** (Composition): Train _has_ Coaches.
- **Uses** (Dependency): Ticket _uses_ Payment.

---

### **4. Design Patterns**

- Do we need:

  - **Singleton** → One instance only (ReservationSystem, ParkingLot).
  - **Strategy** → Multiple interchangeable algorithms (Payment, Parking allocation).
  - **Factory** → Object creation (Tickets, Accounts).
  - **Observer** → Notifications (Waitlist, Alerts).
  - **State** → Behavior change (ATM, Order states).

---

### **5. Core Methods (APIs)**

- What operations should each class support?
- Example:

  - `parkVehicle(vehicle)`
  - `unparkVehicle(ticketId)`
  - `searchTrains(source, destination, date)`
  - `processPayment(amount)`

---

### **6. Edge Cases**

- What could go wrong?

  - No available seats/spots.
  - Multiple users booking same resource.
  - Payment failure.
  - Invalid input.

---

### **7. Walk Through a Flow**

- Pick one use case and simulate step by step.
- Example (Booking a train ticket):

  1. Passenger searches train.
  2. System shows available trains/seats.
  3. Passenger selects train → makes payment.
  4. Seat locked, Ticket issued.
  5. If cancelled, seat released, refund processed.

---
