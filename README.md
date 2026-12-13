# Cinema Ticket Booking System (Java Console Application)

**Course:** IT-OOPROG21 — Object-Oriented Programming  
**Section:** 2E  
**Group Members:**
* **Carl R. Salazar** (`@SalazarCarl`)
* **[Kyra Kay Tomaquin]** (`@wawmatcha`)

---

## Project Overview & Features
A menu-driven Java console application for a cinema ticket booking system built using Object-Oriented Programming principles.

* **Multi-Screening Support:** Independent seat availability across 4 movies, 3 screen formats (`2D`, `4DX`, `IMAX`), and 4 showtimes using a 4D `Seat` array.
* **Seat Booking & Cancellation:** View real-time seat status (`Open` / `Booked`), purchase multiple Regular or VIP seats in a single transaction, and cancel booked seats back to `Open`.
* **Dynamic Pricing & Snacks:** Computes seat prices based on seat tier (`RegularSeat` vs. `VipSeat`) plus screen surcharges (`2D`, `4DX`, `IMAX`), with optional popcorn/drink add-ons and automatic free chips & bottled water perks for `IMAX` tickets.
* **Step-by-Step Navigation & Input Validation:** Supports backward navigation (`0` to go back) at every step, case-insensitive seat code matching, and centralized input validation (`getValidInt`) to prevent crashes on invalid entries.

---

## Class Diagram & Package Architecture

![Class Diagram](class-diagram.png)

```text
Final-project-Cinema-Ticket-Booking/
├── app/
│   └── BookingApp.java        # Main controller, menu loop, booking & cancel workflows
├── contracts/
│   └── Bookable.java          # Interface defining book() and cancel()
├── seats/
│   ├── Seat.java              # Abstract parent class (encapsulates seatNumber, status)
│   ├── RegularSeat.java       # Subclass of Seat (PHP 250.00 base price)
│   └── VipSeat.java           # Subclass of Seat (PHP 450.00 base price)
└── cinema/
    ├── Movie.java             # Movie details (title, genre, rating, showtimes)
    ├── Screen.java            # Screen format, extra charge, and computeTotal()
    └── Snack.java             # Snack item name and price
```

---

## Member Contributions

* **Carl R. Salazar (`@SalazarCarl`):**
  * Initial seat booking system architecture and main menu workflow
  * Seat hierarchy (`Seat`, `RegularSeat`, `VipSeat`), `Bookable` interface, and polymorphic `createSeatLayout()`
  * 4D `allSeats` array for separate seat tracking per movie, screen, and showtime
  * Multi-seat selection, step-by-step navigation, input validation (`getValidInt`), and package organization

* **[Kyra Kay Tomaquin] (`@wawmatcha`):**
  * `Movie` model and movie selection feature
  * `Screen` model, screen formats (`2D`, `4DX`, `IMAX`), and extra charge pricing (`computeTotal`)
  * Itemized booking price preview
  * `Snack` model, optional popcorn/drink ordering, and IMAX freebies integration

---

## How to Compile and Run

1. Open a terminal or Git Bash inside the project root directory (`Final-project-Cinema-Ticket-Booking`).
2. Compile all Java source files across packages:
   ```bash
   javac app/*.java contracts/*.java seats/*.java cinema/*.java
   ```
3. Run the application:
   ```bash
   java app.BookingApp
   ```

---

## Sample Run

```text
=== TICKET BOOKING SYSTEM ===
1. Book Tickets
2. Cancel a Booked Seat
3. Exit
Choice: 1

--- STEP 1: SELECT MOVIE ---
1. Resident Evil | Horror | R-16
2. Project Hail Mary | Sci-Fi | PG-13
3. Hidden Figures | Drama | PG
4. Avengers: Doomsday | Action | PG-13
0. Back to Main Menu
Enter movie number: 2
Selected: Project Hail Mary (RATED PG-13)

--- STEP 2: SELECT SCREEN (Project Hail Mary) ---
1. 2D | + PHP 175.00
2. 4DX | + PHP 175.00
3. IMAX | + PHP 275.00
0. Back to Movies
Enter screen number: 3
Selected: IMAX

--- STEP 3: SELECT TIME (Project Hail Mary | IMAX) ---
1. 10:00 AM
2. 1:30 PM
3. 3:30 PM
4. 5:30 PM
0. Back to Screens
Enter time number: 1
Selected: 10:00 AM

--- AVAILABLE SEATS (Project Hail Mary | IMAX | 10:00 AM) ---
Seat | Type | Base Price | Status
------------------------------------
A1 | Regular | PHP 250.00 | Open
A2 | Regular | PHP 250.00 | Open
A3 | Regular | PHP 250.00 | Open
B1 | Regular | PHP 250.00 | Open
B2 | Regular | PHP 250.00 | Open
B3 | Regular | PHP 250.00 | Open
V1 | Vip | PHP 450.00 | Open
V2 | Vip | PHP 450.00 | Open
V3 | Vip | PHP 450.00 | Open

How many seats would you like to purchase? (Available: 9, or 0 to go back): 2
Enter seat code #1 (e.g., A1, V1, or 0 to go back): A2
Enter seat code #2 (e.g., A1, V1, or 0 to go back): A1

--- SNACKS (optional) ---
IMAX perk: FREE chips and bottled water for every ticket!
1. Popcorn - PHP 150.00 each (choose your flavor at the counter)
2. Drinks
0. Skip snacks - continue to booking preview
Choice: 1
How many popcorn? (0 to remove, max 2): 1
Popcorn x1 added.

--- SNACKS (optional) ---
IMAX perk: FREE chips and bottled water for every ticket!
Your snacks so far:
  Popcorn x1
1. Popcorn - PHP 150.00 each (choose your flavor at the counter)
2. Drinks
0. Done - continue to booking preview
Choice: 2

--- DRINKS ---
1. Coke - PHP 80.00
2. Sprite - PHP 80.00
3. Royal - PHP 80.00
4. Bottled Water - PHP 50.00
0. No drink
Enter drink number: 1
How many Coke? (max 2): 2
Coke x2 added.

--- SNACKS (optional) ---
IMAX perk: FREE chips and bottled water for every ticket!
Your snacks so far:
  Popcorn x1
  Coke x2
1. Popcorn - PHP 150.00 each (choose your flavor at the counter)
2. Drinks
0. Done - continue to booking preview
Choice: 0

========= BOOKING PREVIEW =========
Movie  : Project Hail Mary (PG-13)
Screen : IMAX
Time   : 10:00 AM
-----------------------------------
Seat A2 (Regular) : PHP 525.00
Seat A1 (Regular) : PHP 525.00
Popcorn x1 : PHP 150.00
  (flavor: choose at the counter)
Coke x2 : PHP 160.00
FREE (IMAX): 2 chips + 2 bottled water
-----------------------------------
TOTAL PRICE : PHP 1360.00
===================================
1. Confirm Booking
2. Cancel Booking
0. Back to Seat Selection (resets seats & snacks)
Choice: 1
Success: 2 seat(s) booked!
Your snacks are paid. Claim them at the counter.
Tell the counter which popcorn flavor you want.
```