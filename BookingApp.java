import java.util.Scanner;

public class BookingApp {

    public static void printSeatDetails(Seat seat) {
        System.out.println(seat.getSeatNumber() + " | "
            + seat.getSeatType() + " | PHP "
            + String.format("%.2f", seat.getPrice()) + " | "
            + seat.getStatus());
    }

    public static void bookSeatItem(Bookable item) {
        item.book();
    }

    public static void cancelSeatItem(Bookable item) {
        item.cancel();
    }

    public static void printMovieDetails(int number, Movie movie) {
        System.out.println(number + ". " + movie.getTitle() + " | "
            + movie.getGenre() + " | "
            + movie.getRates());
    }

    public static void printScreenDetails(int number, Screen screen) {
        System.out.println(number + ". " + screen.getName()
            + " | + PHP " + String.format("%.2f", screen.getExtraCharge()));
    }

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] times = {"10:00 AM", "1:30 PM", "3:30 PM", "5:30 PM"};

        Movie[] movies = {
            new Movie("Resident Evil", "Horror", "R-16", times),
            new Movie("Project Hail Mary", "Sci-Fi", "PG-13", times),
            new Movie("Hidden Figures", "Drama", "PG", times),
            new Movie("Avengers: Doomsday", "Action", "PG-13", times)
        };

        Screen[] screens = {
            new Screen("2D", 175.00),
            new Screen("4DX", 175.00),
            new Screen("IMAX", 275.00)
        };
        
        Snack popcorn = new Snack("Popcorn", 150.00);
        Snack[] drinks = {   
            new Snack("Coke", 80.00),
            new Snack("Sprite", 80.00),
            new Snack("Royal", 80.00),
            new Snack("Bottled Water", 50.00)
            
        };

        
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
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                int step = 1;
                int movieIndex = -1;
                int screenIndex = -1;
                int timeIndex = -1;

                while (step >= 1 && step <= 4) {
                    if (step == 1) {
                        System.out.println("\n--- STEP 1: SELECT MOVIE ---");
                        for (int i = 0; i < movies.length; i++) {
                            printMovieDetails(i + 1, movies[i]);
                        }
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Enter movie number: ");
                        int movieChoice = sc.nextInt();
                        sc.nextLine();

                        if (movieChoice == 0) {
                            step = 0;
                        } else if (movieChoice < 1 || movieChoice > movies.length) {
                            System.out.println("Error: Movie " + movieChoice + " does not exist. Try again.");
                        } else {
                            movieIndex = movieChoice - 1;
                            System.out.println("Selected: " + movies[movieIndex].getTitle() + " (RATED " + movies[movieIndex].getRates() + ")");
                            step = 2;
                        }

                    } else if (step == 2) {
                        System.out.println("\n--- STEP 2: SELECT SCREEN (" + movies[movieIndex].getTitle() + ") ---");
                        for (int i = 0; i < screens.length; i++) {
                            printScreenDetails(i + 1, screens[i]);
                        }
                        System.out.println("0. Back to Movies");
                        System.out.print("Enter screen number: ");
                        int screenChoice = sc.nextInt();
                        sc.nextLine();

                        if (screenChoice == 0) {
                            step = 1;
                        } else if (screenChoice < 1 || screenChoice > screens.length) {
                            System.out.println("Error: Screen " + screenChoice + " does not exist. Try again.");
                        } else {
                            screenIndex = screenChoice - 1;
                            System.out.println("Selected: " + screens[screenIndex].getName());
                            step = 3;
                        }

                    } else if (step == 3) {
                        String[] showtimes = movies[movieIndex].getShowtimes();
                        System.out.println("\n--- STEP 3: SELECT TIME (" + movies[movieIndex].getTitle() + " | " + screens[screenIndex].getName() + ") ---");
                        for (int i = 0; i < showtimes.length; i++) {
                            System.out.println((i + 1) + ". " + showtimes[i]);
                        }
                        System.out.println("0. Back to Screens");
                        System.out.print("Enter time number: ");
                        int timeChoice = sc.nextInt();
                        sc.nextLine();

                        if (timeChoice == 0) {
                            step = 2;
                        } else if (timeChoice < 1 || timeChoice > showtimes.length) {
                            System.out.println("Error: Time " + timeChoice + " does not exist. Try again.");
                        } else {
                            timeIndex = timeChoice - 1;
                            System.out.println("Selected: " + showtimes[timeIndex]);
                            step = 4;
                        }

                    } else if (step == 4) {
                        Movie selectedMovie = movies[movieIndex];
                        Screen selectedScreen = screens[screenIndex];
                        String selectedTime = selectedMovie.getShowtimes()[timeIndex];
                        Seat[] seats = allSeats[movieIndex][screenIndex][timeIndex];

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
                            System.out.print("\nHow many seats would you like to purchase? (Available: " + openCount + ", or 0 to go back): ");
                            int seatQuantity = sc.nextInt();
                            sc.nextLine();

                            if (seatQuantity == 0) {
                                step = 3;
                            } else if (seatQuantity < 1 || seatQuantity > openCount) {
                                System.out.println("Error: Please enter a number between 1 and " + openCount + ".");
                            } else {
                                Seat[] chosenSeats = new Seat[seatQuantity];
                                int pickedCount = 0;
                                boolean wentBack = false;

                                while (pickedCount < seatQuantity && wentBack == false) {
                                    System.out.print("Enter seat code #" + (pickedCount + 1) + " (e.g., A1, V1, or 0 to go back): ");
                                    String code = sc.nextLine();

                                    if (code.equals("0")) {
                                        wentBack = true;
                                    } else {
                                        Seat matchedSeat = null;
                                        for (Seat currentSeat : seats) {
                                            if (currentSeat.getSeatNumber().equals(code)) {
                                                matchedSeat = currentSeat;
                                            }
                                        }

                                        boolean alreadyPicked = false;
                                        for (int i = 0; i < pickedCount; i++) {
                                            if (chosenSeats[i].getSeatNumber().equals(code)) {
                                                alreadyPicked = true;
                                            }
                                        }

                                        if (matchedSeat == null) {
                                            System.out.println("Error: Seat " + code + " does not exist. Try again.");
                                        } else if (matchedSeat.getStatus().equals("Booked")) {
                                            System.out.println("Error: Seat " + code + " is already booked. Pick another.");
                                        } else if (alreadyPicked) {
                                            System.out.println("Error: You already entered seat " + code + ". Pick another.");
                                        } else {
                                            chosenSeats[pickedCount] = matchedSeat;
                                            pickedCount++;
                                        }
                                    }
                                }

                                if (wentBack == false) {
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
                                        System.out.print("Choice: ");
                                        snackChoice = sc.nextInt();
                                        sc.nextLine();
 
                                        if (snackChoice == 1) {   
                                       int qty = -1;
 
                                            while (qty < 0 || qty > seatQuantity) {
                                                System.out.print("How many popcorn? (0 to remove, max " + seatQuantity + "): ");
                                                qty = sc.nextInt();
                                                sc.nextLine();
 
                                                if (qty < 0 || qty > seatQuantity) {
                                                    System.out.println("Error: Popcorn is limited to " + seatQuantity + " (one per ticket). Enter 0 to " + seatQuantity + ".");                                                }
                                            }
 
                                            popcornQty = qty;
                                            System.out.println("Popcorn x" + popcornQty + " added.");
 
                                        } else if (snackChoice == 2) {   
                                            System.out.println("\n--- DRINKS ---");
                                            for (int i = 0; i < drinks.length; i++) {
                                                System.out.println((i + 1) + ". " + drinks[i].getName() + " - PHP " + String.format("%.2f", drinks[i].getPrice()));
                                            }
                                            System.out.println("0. No drink");
                                            
                                          int drinkChoice = -1;
 
                                            while (drinkChoice < 0 || drinkChoice > drinks.length) {
                                                System.out.print("Enter drink number: ");
                                                drinkChoice = sc.nextInt();
                                                sc.nextLine();
 
                                                if (drinkChoice < 0 || drinkChoice > drinks.length) {
                                                    System.out.println("Error: Drink " + drinkChoice + " does not exist.");
                                                }
                                            }
 
                                            if (drinkChoice == 0) {
                                                selectedDrink = null;
                                                drinkQty = 0;
                                                System.out.println("Drink removed.");
                                                
                                                } else {
                                                 int qty = 0;
 
                                                while (qty < 1 || qty > seatQuantity) {
                                                     System.out.print("How many " + drinks[drinkChoice - 1].getName() + "? (max " + seatQuantity + "): ");                                                   
                                                      qty = sc.nextInt();
                                                    sc.nextLine();
 
                                                    if (qty < 1 || qty > seatQuantity) {
                                                       System.out.println("Error: Drinks are limited to " + seatQuantity + " (one per ticket). Enter 1 to " + seatQuantity + ".");                                                   
                                                        }
                                                }
 
                                                selectedDrink = drinks[drinkChoice - 1];
                                                drinkQty = qty;
                                                System.out.println(selectedDrink.getName() + " x" + drinkQty + " added.");
                                                
                                                }
                                       
                                        } else if (snackChoice != 0) {   
                                            System.out.println("Error: Invalid choice. Enter 1, 2, or 0.");
                                        }
                                    }
                                
                               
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

                                    int confirmChoice = -1;
                                    while (confirmChoice != 1 && confirmChoice != 2 && confirmChoice != 0) {
                                        System.out.println("1. Confirm Booking");
                                        System.out.println("2. Cancel Booking");
                                        System.out.println("0. Back to Seat Selection");
                                        System.out.print("Choice: ");
                                        confirmChoice = sc.nextInt();
                                        sc.nextLine();

                                        if (confirmChoice != 1 && confirmChoice != 2 && confirmChoice != 0) {
                                            System.out.println("Error: Invalid choice. Enter 1, 2, or 0.");
                                        }
                                    }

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
                                        
                                        step = 5;                                    } else if (confirmChoice == 2) {
                                        System.out.println("Booking cancelled. No seats were reserved.");
                                        step = 5;
                                    }
                                }
                            }
                        }
                    }
                }

            } else if (choice == 2) {
                int step = 1;
                int movieIndex = -1;
                int screenIndex = -1;
                int timeIndex = -1;

                while (step >= 1 && step <= 4) {
                    if (step == 1) {
                        System.out.println("\n--- SELECT MOVIE TO CANCEL SEAT ---");
                        for (int i = 0; i < movies.length; i++) {
                            printMovieDetails(i + 1, movies[i]);
                        }
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Enter movie number: ");
                        int movieChoice = sc.nextInt();
                        sc.nextLine();

                        if (movieChoice == 0) {
                            step = 0;
                        } else if (movieChoice < 1 || movieChoice > movies.length) {
                            System.out.println("Error: Movie " + movieChoice + " does not exist. Try again.");
                        } else {
                            movieIndex = movieChoice - 1;
                            step = 2;
                        }

                    } else if (step == 2) {
                        System.out.println("\n--- SELECT SCREEN (" + movies[movieIndex].getTitle() + ") ---");
                        for (int i = 0; i < screens.length; i++) {
                            printScreenDetails(i + 1, screens[i]);
                        }
                        System.out.println("0. Back to Movies");
                        System.out.print("Enter screen number: ");
                        int screenChoice = sc.nextInt();
                        sc.nextLine();

                        if (screenChoice == 0) {
                            step = 1;
                        } else if (screenChoice < 1 || screenChoice > screens.length) {
                            System.out.println("Error: Screen " + screenChoice + " does not exist. Try again.");
                        } else {
                            screenIndex = screenChoice - 1;
                            step = 3;
                        }

                    } else if (step == 3) {
                        String[] showtimes = movies[movieIndex].getShowtimes();
                        System.out.println("\n--- SELECT TIME (" + movies[movieIndex].getTitle() + " | " + screens[screenIndex].getName() + ") ---");
                        for (int i = 0; i < showtimes.length; i++) {
                            System.out.println((i + 1) + ". " + showtimes[i]);
                        }
                        System.out.println("0. Back to Screens");
                        System.out.print("Enter time number: ");
                        int timeChoice = sc.nextInt();
                        sc.nextLine();

                        if (timeChoice == 0) {
                            step = 2;
                        } else if (timeChoice < 1 || timeChoice > showtimes.length) {
                            System.out.println("Error: Time " + timeChoice + " does not exist. Try again.");
                        } else {
                            timeIndex = timeChoice - 1;
                            step = 4;
                        }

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
                            String cancelCode = sc.nextLine();

                            if (cancelCode.equals("0")) {
                                step = 3;
                            } else {
                                Seat foundSeat = null;
                                for (Seat currentSeat : seats) {
                                    if (currentSeat.getSeatNumber().equals(cancelCode)) {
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

            } else if (choice == 3) {
                System.out.println("Thank you for using Ticket Booking System. Goodbye!");
                running = false;

            } else {
                System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }
}