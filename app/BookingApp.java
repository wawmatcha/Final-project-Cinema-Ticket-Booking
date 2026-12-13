//package and imports
package app;

import java.util.Scanner;
import contracts.Bookable;
import seats.Seat;
import seats.RegularSeat;
import seats.VipSeat;
import cinema.Movie;
import cinema.Screen;
import cinema.Snack;

public class BookingApp {

//displays seat code
    public static void printSeatDetails(Seat seat) {
        System.out.println(seat.getSeatNumber() + " | "
            + seat.getSeatType() + " | PHP "
            + String.format("%.2f", seat.getPrice()) + " | "
            + seat.getStatus());
    }

//marks a seat booked
    public static void bookSeatItem(Bookable item) {
        item.book();
    }

//cancel seats that are booked
    public static void cancelSeatItem(Bookable item) {
        item.cancel();
    }

//displays movies
    public static void printMovieDetails(int number, Movie movie) {
        System.out.println(number + ". " + movie.getTitle() + " | "
            + movie.getGenre() + " | "
            + movie.getRates());
    }

//displays type of screeb
    public static void printScreenDetails(int number, Screen screen) {
        System.out.println(number + ". " + screen.getName()
            + " | + PHP " + String.format("%.2f", screen.getExtraCharge()));
    }

//polymorphic array that creates fresh objects for each screening
    public static Seat[] createSeatLayout() {
        return new Seat[] {
            new RegularSeat("A1", "Open"),
            new RegularSeat("A2", "Open"),
            new RegularSeat("A3", "Open"),
            new RegularSeat("B1", "Open"),
            new RegularSeat("B2", "Open"),
            new RegularSeat("B3", "Open"),
            new VipSeat("V1", "Open"),
            new VipSeat("V2", "Open"),
            new VipSeat("V3", "Open")
        };
    }

//error input checker
    public static int getValidInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Error: Please enter a number between " + min + " and " + max + ".");
            } else {
                String invalid = sc.nextLine();
                System.out.println("Error: '" + invalid + "' is not a valid number. Try again.");
            }
        }
    }

//main method starts
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//initialization or creating objects for screening
//time
        String[] times = {"10:00 AM", "1:30 PM", "3:30 PM", "5:30 PM"};

//movies
        Movie[] movies = {
            new Movie("Resident Evil", "Horror", "R-16", times),
            new Movie("Project Hail Mary", "Sci-Fi", "PG-13", times),
            new Movie("Hidden Figures", "Drama", "PG", times),
            new Movie("Avengers: Doomsday", "Action", "PG-13", times)
        };

//screens
        Screen[] screens = {
            new Screen("2D", 175.00),
            new Screen("4DX", 175.00),
            new Screen("IMAX", 275.00)
        };

//for snacks
        Snack popcorn = new Snack("Popcorn", 150.00);
        Snack[] drinks = {
            new Snack("Coke", 80.00),
            new Snack("Sprite", 80.00),
            new Snack("Royal", 80.00),
            new Snack("Bottled Water", 50.00)
        };

//4D array that assigns an independent seat layout to every combination in screening
        Seat[][][][] allSeats = new Seat[movies.length][screens.length][times.length][];
        for (int m = 0; m < movies.length; m++) {
            for (int s = 0; s < screens.length; s++) {
                for (int t = 0; t < times.length; t++) {
                    allSeats[m][s][t] = createSeatLayout();
                }
            }
        }

        boolean running = true;

        while (running) {
            System.out.println("\n=== TICKET BOOKING SYSTEM ===");
            System.out.println("1. Book Tickets");
            System.out.println("2. Cancel a Booked Seat");
            System.out.println("3. Exit");

            int choice = getValidInt(sc, "Choice: ", 1, 3);

//choice 1
            if (choice == 1) {
                int step = 1;
                int movieIndex = -1;
                int screenIndex = -1;
                int timeIndex = -1;

                while (step >= 1 && step <= 4) {
//choice 1.1: select movie
                    if (step == 1) {
                        System.out.println("\n--- STEP 1: SELECT MOVIE ---");
                        for (int i = 0; i < movies.length; i++) {
                            printMovieDetails(i + 1, movies[i]);
                        }
                        System.out.println("0. Back to Main Menu");
                        int movieChoice = getValidInt(sc, "Enter movie number: ", 0, movies.length);

                        if (movieChoice == 0) {
                            step = 0;
                        } else {
                            movieIndex = movieChoice - 1;
                            System.out.println("Selected: " + movies[movieIndex].getTitle() + " (RATED " + movies[movieIndex].getRates() + ")");
                            step = 2;
                        }

//choice 1.2: select screen
                    } else if (step == 2) {
                        System.out.println("\n--- STEP 2: SELECT SCREEN (" + movies[movieIndex].getTitle() + ") ---");
                        for (int i = 0; i < screens.length; i++) {
                            printScreenDetails(i + 1, screens[i]);
                        }
                        System.out.println("0. Back to Movies");
                        int screenChoice = getValidInt(sc, "Enter screen number: ", 0, screens.length);

                        if (screenChoice == 0) {
                            step = 1;
                        } else {
                            screenIndex = screenChoice - 1;
                            System.out.println("Selected: " + screens[screenIndex].getName());
                            step = 3;
                        }

//choice 1.3: select time
                    } else if (step == 3) {
                        String[] showtimes = movies[movieIndex].getShowtimes();
                        System.out.println("\n--- STEP 3: SELECT TIME (" + movies[movieIndex].getTitle() + " | " + screens[screenIndex].getName() + ") ---");
                        for (int i = 0; i < showtimes.length; i++) {
                            System.out.println((i + 1) + ". " + showtimes[i]);
                        }
                        System.out.println("0. Back to Screens");
                        int timeChoice = getValidInt(sc, "Enter time number: ", 0, showtimes.length);

                        if (timeChoice == 0) {
                            step = 2;
                        } else {
                            timeIndex = timeChoice - 1;
                            System.out.println("Selected: " + showtimes[timeIndex]);
                            step = 4;
                        }

//choice 1.4: seats, snacks, and booking preview
                    } else if (step == 4) {
                        Movie selectedMovie = movies[movieIndex];
                        Screen selectedScreen = screens[screenIndex];
                        String selectedTime = selectedMovie.getShowtimes()[timeIndex];
                        Seat[] seats = allSeats[movieIndex][screenIndex][timeIndex];

//choice 1.4a: display available seats
                        int openCount = 0;
                        System.out.println("\n--- AVAILABLE SEATS (" + selectedMovie.getTitle() + " | " + selectedScreen.getName() + " | " + selectedTime + ") ---");
                        System.out.println("Seat | Type | Base Price | Status");
                        System.out.println("------------------------------------");
                        for (Seat currentSeat : seats) {
                            printSeatDetails(currentSeat);
                            if (currentSeat.getStatus().equals("Open")) {
                                openCount++;
                            }
                        }

                        if (openCount == 0) {
                            System.out.println("Sorry, all seats for this screening are already booked.");
                            step = 3;
                        } else {
//choice 1.4b: seat quantity and seat code selection
                            int seatQuantity = getValidInt(sc, "\nHow many seats would you like to purchase? (Available: " + openCount + ", or 0 to go back): ", 0, openCount);

                            if (seatQuantity == 0) {
                                step = 3;
                            } else {
                                Seat[] chosenSeats = new Seat[seatQuantity];
                                int pickedCount = 0;
                                boolean wentBack = false;

                                while (pickedCount < seatQuantity && !wentBack) {
                                    System.out.print("Enter seat code #" + (pickedCount + 1) + " (e.g., A1, V1, or 0 to go back): ");
                                    String code = sc.nextLine().trim();

                                    if (code.equals("0")) {
                                        wentBack = true;
                                    } else {
                                        Seat matchedSeat = null;
                                        for (Seat currentSeat : seats) {
                                            if (currentSeat.getSeatNumber().equalsIgnoreCase(code)) {
                                                matchedSeat = currentSeat;
                                            }
                                        }

                                        boolean alreadyPicked = false;
                                        for (int i = 0; i < pickedCount; i++) {
                                            if (chosenSeats[i].getSeatNumber().equalsIgnoreCase(code)) {
                                                alreadyPicked = true;
                                            }
                                        }

                                        if (matchedSeat == null) {
                                            System.out.println("Error: Seat " + code + " does not exist. Try again.");
                                        } else if (matchedSeat.getStatus().equals("Booked")) {
                                            System.out.println("Error: Seat " + matchedSeat.getSeatNumber() + " is already booked. Pick another.");
                                        } else if (alreadyPicked) {
                                            System.out.println("Error: You already entered seat " + matchedSeat.getSeatNumber() + ". Pick another.");
                                        } else {
                                            chosenSeats[pickedCount] = matchedSeat;
                                            pickedCount++;
                                        }
                                    }
                                }

//choice 1.4c: optional snacks and IMAX perk
                                if (!wentBack) {
                                    boolean isImax = selectedScreen.getName().equals("IMAX");
                                    int popcornQty = 0;
                                    Snack selectedDrink = null;
                                    int drinkQty = 0;
                                    int snackChoice = -1;

                                    while (snackChoice != 0) {
                                        System.out.println("\n--- SNACKS (optional) ---");
                                        if (isImax) {
                                            System.out.println("IMAX perk: FREE chips and bottled water for every ticket!");
                                        }

                                        if (popcornQty > 0 || selectedDrink != null) {
                                            System.out.println("Your snacks so far:");
                                            if (popcornQty > 0) {
                                                System.out.println("  Popcorn x" + popcornQty);
                                            }
                                            if (selectedDrink != null) {
                                                System.out.println("  " + selectedDrink.getName() + " x" + drinkQty);
                                            }
                                        }

                                        System.out.println("1. Popcorn - PHP " + String.format("%.2f", popcorn.getPrice()) + " each (choose your flavor at the counter)");
                                        System.out.println("2. Drinks");
                                        if (popcornQty > 0 || selectedDrink != null) {
                                            System.out.println("0. Done - continue to booking preview");
                                        } else {
                                            System.out.println("0. Skip snacks - continue to booking preview");
                                        }
                                        snackChoice = getValidInt(sc, "Choice: ", 0, 2);

//choice 1.4c-1: popcorn quantity
                                        if (snackChoice == 1) {
                                            popcornQty = getValidInt(sc, "How many popcorn? (0 to remove, max " + seatQuantity + "): ", 0, seatQuantity);
                                            System.out.println("Popcorn x" + popcornQty + " added.");

//choice 1.4c-2: drink selection and quantity
                                        } else if (snackChoice == 2) {
                                            System.out.println("\n--- DRINKS ---");
                                            for (int i = 0; i < drinks.length; i++) {
                                                System.out.println((i + 1) + ". " + drinks[i].getName() + " - PHP " + String.format("%.2f", drinks[i].getPrice()));
                                            }
                                            System.out.println("0. No drink");

                                            int drinkChoice = getValidInt(sc, "Enter drink number: ", 0, drinks.length);

                                            if (drinkChoice == 0) {
                                                selectedDrink = null;
                                                drinkQty = 0;
                                                System.out.println("Drink removed.");
                                            } else {
                                                int qty = getValidInt(sc, "How many " + drinks[drinkChoice - 1].getName() + "? (max " + seatQuantity + "): ", 1, seatQuantity);
                                                if (selectedDrink != null && !selectedDrink.getName().equals(drinks[drinkChoice - 1].getName())) {
                                                    System.out.println("Note: Replaced " + selectedDrink.getName() + " with " + drinks[drinkChoice - 1].getName() + ".");
                                                }
                                                selectedDrink = drinks[drinkChoice - 1];
                                                drinkQty = qty;
                                                System.out.println(selectedDrink.getName() + " x" + drinkQty + " added.");
                                            }
                                        }
                                    }

//choice 1.4d: compute total price and display booking preview
                                    double grandTotal = 0;
                                    System.out.println("\n========= BOOKING PREVIEW =========");
                                    System.out.println("Movie  : " + selectedMovie.getTitle() + " (" + selectedMovie.getRates() + ")");
                                    System.out.println("Screen : " + selectedScreen.getName());
                                    System.out.println("Time   : " + selectedTime);
                                    System.out.println("-----------------------------------");

                                    for (int i = 0; i < chosenSeats.length; i++) {
                                        Seat s = chosenSeats[i];
                                        double seatTotal = selectedScreen.computeTotal(s.getPrice());
                                        grandTotal += seatTotal;
                                        System.out.println("Seat " + s.getSeatNumber() + " (" + s.getSeatType() + ") : PHP " + String.format("%.2f", seatTotal));
                                    }

                                    if (popcornQty > 0) {
                                        double popcornTotal = popcornQty * popcorn.getPrice();
                                        grandTotal += popcornTotal;
                                        System.out.println("Popcorn x" + popcornQty + " : PHP " + String.format("%.2f", popcornTotal));
                                        System.out.println("  (flavor: choose at the counter)");
                                    }

                                    if (selectedDrink != null) {
                                        double drinkTotal = drinkQty * selectedDrink.getPrice();
                                        grandTotal += drinkTotal;
                                        System.out.println(selectedDrink.getName() + " x" + drinkQty + " : PHP " + String.format("%.2f", drinkTotal));
                                    }

                                    if (isImax) {
                                        System.out.println("FREE (IMAX): " + seatQuantity + " chips + " + seatQuantity + " bottled water");
                                    }

                                    System.out.println("-----------------------------------");
                                    System.out.println("TOTAL PRICE : PHP " + String.format("%.2f", grandTotal));
                                    System.out.println("===================================");

//choice 1.4e: confirm or cancel booking
                                    System.out.println("1. Confirm Booking");
                                    System.out.println("2. Cancel Booking");
                                    System.out.println("0. Back to Seat Selection (resets seats & snacks)");
                                    int confirmChoice = getValidInt(sc, "Choice: ", 0, 2);

                                    if (confirmChoice == 1) {
                                        for (int i = 0; i < chosenSeats.length; i++) {
                                            bookSeatItem((Bookable) chosenSeats[i]);
                                        }
                                        System.out.println("Success: " + seatQuantity + " seat(s) booked!");

                                        if (popcornQty > 0 || selectedDrink != null || isImax) {
                                            System.out.println("Your snacks are paid. Claim them at the counter.");
                                        }
                                        if (popcornQty > 0) {
                                            System.out.println("Tell the counter which popcorn flavor you want.");
                                        }

                                        step = 5;
                                    } else if (confirmChoice == 2) {
                                        System.out.println("Booking cancelled. No seats were reserved.");
                                        step = 5;
                                    }
                                }
                            }
                        }
                    }
                }

//choice 2
            } else if (choice == 2) {
                int step = 1;
                int movieIndex = -1;
                int screenIndex = -1;
                int timeIndex = -1;

                while (step >= 1 && step <= 4) {
//choice 2.1: select movie to cancel
                    if (step == 1) {
                        System.out.println("\n--- SELECT MOVIE TO CANCEL SEAT ---");
                        for (int i = 0; i < movies.length; i++) {
                            printMovieDetails(i + 1, movies[i]);
                        }
                        System.out.println("0. Back to Main Menu");
                        int movieChoice = getValidInt(sc, "Enter movie number: ", 0, movies.length);

                        if (movieChoice == 0) {
                            step = 0;
                        } else {
                            movieIndex = movieChoice - 1;
                            step = 2;
                        }

//choice 2.2: select screen to cancel
                    } else if (step == 2) {
                        System.out.println("\n--- SELECT SCREEN (" + movies[movieIndex].getTitle() + ") ---");
                        for (int i = 0; i < screens.length; i++) {
                            printScreenDetails(i + 1, screens[i]);
                        }
                        System.out.println("0. Back to Movies");
                        int screenChoice = getValidInt(sc, "Enter screen number: ", 0, screens.length);

                        if (screenChoice == 0) {
                            step = 1;
                        } else {
                            screenIndex = screenChoice - 1;
                            step = 3;
                        }

//choice 2.3: select time to cancel
                    } else if (step == 3) {
                        String[] showtimes = movies[movieIndex].getShowtimes();
                        System.out.println("\n--- SELECT TIME (" + movies[movieIndex].getTitle() + " | " + screens[screenIndex].getName() + ") ---");
                        for (int i = 0; i < showtimes.length; i++) {
                            System.out.println((i + 1) + ". " + showtimes[i]);
                        }
                        System.out.println("0. Back to Screens");
                        int timeChoice = getValidInt(sc, "Enter time number: ", 0, showtimes.length);

                        if (timeChoice == 0) {
                            step = 2;
                        } else {
                            timeIndex = timeChoice - 1;
                            step = 4;
                        }

//choice 2.4: enter booked seat code to cancel
                    } else if (step == 4) {
                        Seat[] seats = allSeats[movieIndex][screenIndex][timeIndex];

                        int bookedCount = 0;
                        System.out.println("\nSeat | Type | Base Price | Status");
                        System.out.println("------------------------------------");
                        for (Seat currentSeat : seats) {
                            printSeatDetails(currentSeat);
                            if (currentSeat.getStatus().equals("Booked")) {
                                bookedCount++;
                            }
                        }

                        if (bookedCount == 0) {
                            System.out.println("\nNo seats are currently booked for this screening.");
                            step = 3;
                        } else {
                            System.out.print("\nEnter seat code to cancel (e.g., A1, V1, or 0 to go back): ");
                            String cancelCode = sc.nextLine().trim();

                            if (cancelCode.equals("0")) {
                                step = 3;
                            } else {
                                Seat foundSeat = null;
                                for (Seat currentSeat : seats) {
                                    if (currentSeat.getSeatNumber().equalsIgnoreCase(cancelCode)) {
                                        foundSeat = currentSeat;
                                    }
                                }

                                if (foundSeat == null) {
                                    System.out.println("Error: Seat " + cancelCode + " does not exist. Try again.");
                                } else if (foundSeat.getStatus().equals("Open")) {
                                    System.out.println("Error: Seat " + foundSeat.getSeatNumber() + " is already Open. Pick a booked seat.");
                                } else {
                                    cancelSeatItem((Bookable) foundSeat);
                                    System.out.println("Success: Seat " + foundSeat.getSeatNumber() + " is now Open!");
                                    step = 5;
                                }
                            }
                        }
                    }
                }


//choice 3
            } else if (choice == 3) {
                System.out.println("Thank you for using Ticket Booking System. Goodbye!");
                running = false;
            }
        }
    }
}