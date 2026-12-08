import java.util.Scanner;

public class BookingApp {

    public static void printSeatDetails(Seat seat) {
        System.out.println(seat.getSeatNumber() + " | "
            + seat.getSeatType() + " | "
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

    // Helper method to generate a fresh 9-seat layout for each screening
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

        // Separate seat array for every [movie][time][screen]
        Seat[][][][] allSeats = new Seat[movies.length][times.length][screens.length][];
        for (int m = 0; m < movies.length; m++) {
            for (int t = 0; t < times.length; t++) {
                for (int s = 0; s < screens.length; s++) {
                    allSeats[m][t][s] = createSeatLayout();
                }
            }
        }

        int selectedMovieIndex = -1;
        int selectedTimeIndex = -1;
        int selectedScreenIndex = -1;

        boolean running = true;

        while (running) {

            if (selectedScreenIndex == -1) {
                System.out.println("\n=== TICKET BOOKING SYSTEM ===");
                System.out.println("1. Select a Movie");
                System.out.println("2. Exit");
                System.out.print("Choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.println("\nIn Theaters Now:");
                    System.out.println("Movie | Genre | Rating");
                    System.out.println("-----------------------");
                    for (int i = 0; i < movies.length; i++) {
                        printMovieDetails(i + 1, movies[i]);
                    }
                    System.out.print("Enter movie number: ");
                    int movieChoice = sc.nextInt();
                    sc.nextLine();

                    if (movieChoice < 1 || movieChoice > movies.length) {
                        System.out.println("Error: Movie " + movieChoice + " does not exist.");
                    } else {
                        selectedMovieIndex = movieChoice - 1;
                        Movie selectedMovie = movies[selectedMovieIndex];
                        System.out.println("Movie Title picked: " + selectedMovie.getTitle());
                        System.out.println("RATED " + selectedMovie.getRates());

                        String[] showtimes = selectedMovie.getShowtimes();
                        System.out.println("\nSELECT TIME:");
                        for (int i = 0; i < showtimes.length; i++) {
                            System.out.println((i + 1) + ". " + showtimes[i]);
                        }
                        System.out.print("Enter time number: ");
                        int timeChoice = sc.nextInt();
                        sc.nextLine();

                        if (timeChoice < 1 || timeChoice > showtimes.length) {
                            System.out.println("Error: Time " + timeChoice + " does not exist.");
                            selectedMovieIndex = -1;
                        } else {
                            selectedTimeIndex = timeChoice - 1;
                            System.out.println("Time: " + showtimes[selectedTimeIndex]);

                            System.out.println("\nSELECT SCREEN:");
                            for (int i = 0; i < screens.length; i++) {
                                printScreenDetails(i + 1, screens[i]);
                            }

                            System.out.print("Enter screen number: ");
                            int screenChoice = sc.nextInt();
                            sc.nextLine();

                            if (screenChoice < 1 || screenChoice > screens.length) {
                                System.out.println("Error: Screen " + screenChoice + " does not exist.");
                                selectedMovieIndex = -1;
                                selectedTimeIndex = -1;
                            } else {
                                selectedScreenIndex = screenChoice - 1;
                                System.out.println("Screen: " + screens[selectedScreenIndex].getName());
                            }
                        }
                    }

                } else if (choice == 2) {
                    System.out.println("Thank you for using Ticket Booking System. Goodbye!");
                    running = false;

                } else {
                    System.out.println("Invalid choice. Please enter 1-2.");
                }

            } else {
                Movie selectedMovie = movies[selectedMovieIndex];
                String selectedTime = selectedMovie.getShowtimes()[selectedTimeIndex];
                Screen selectedScreen = screens[selectedScreenIndex];
                Seat[] seats = allSeats[selectedMovieIndex][selectedTimeIndex][selectedScreenIndex];

                System.out.println("\n=== TICKET BOOKING SYSTEM ===");
                System.out.println(selectedMovie.getTitle() + " | " + selectedTime + " | " + selectedScreen.getName());
                System.out.println("1. Book a Seat");
                System.out.println("2. Cancel a Booked Seat");
                System.out.println("3. Back to Movies");
                System.out.println("4. Exit");
                System.out.print("Choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.println("\nSeat | Type | Status");
                    System.out.println("-----------------------");
                    for (Seat currentSeat : seats) {
                        printSeatDetails(currentSeat);
                    }

                    System.out.print("\nEnter seat number to book (e.g., A1, V1): ");
                    String bookCode = sc.nextLine();
                    Seat foundSeat = null;

                    for (Seat currentSeat : seats) {
                        if (currentSeat.getSeatNumber().equals(bookCode)) {
                            foundSeat = currentSeat;
                        }
                    }

                    if (foundSeat == null) {
                        System.out.println("Error: Seat " + bookCode + " does not exist.");
                    } else {
                        if (foundSeat.getStatus().equals("Booked")) {
                            System.out.println("Error: Seat " + foundSeat.getSeatNumber() + " is already booked.");
                        } else {
                            double total = selectedScreen.computeTotal(foundSeat.getPrice());

                            System.out.println("Preview price: PHP " + String.format("%.2f", total)
                                + " (" + foundSeat.getSeatType() + " seat + " + selectedScreen.getName() + " screen)");
                            System.out.println("1. Book Seat");
                            System.out.println("2. Cancel");
                            System.out.print("Choice: ");
                            int bookChoice = sc.nextInt();
                            sc.nextLine();

                            if (bookChoice != 1) {
                                System.out.println("Booking cancelled. Seat " + foundSeat.getSeatNumber() + " is still Open.");
                            } else {
                                bookSeatItem((Bookable) foundSeat);
                                System.out.println("Success: Seat " + foundSeat.getSeatNumber() + " is now Booked!");

                                selectedMovieIndex = -1;
                                selectedTimeIndex = -1;
                                selectedScreenIndex = -1;
                            }
                        }
                    }

                } else if (choice == 2) {
                    System.out.println("\nSeat | Type | Status");
                    System.out.println("-----------------------");
                    for (Seat currentSeat : seats) {
                        printSeatDetails(currentSeat);
                    }

                    System.out.print("\nEnter seat number to cancel (e.g., A1, V1): ");
                    String cancelCode = sc.nextLine();
                    Seat foundSeat = null;

                    for (Seat currentSeat : seats) {
                        if (currentSeat.getSeatNumber().equals(cancelCode)) {
                            foundSeat = currentSeat;
                        }
                    }

                    if (foundSeat == null) {
                        System.out.println("Error: Seat " + cancelCode + " does not exist.");
                    } else {
                        if (foundSeat.getStatus().equals("Open")) {
                            System.out.println("Error: Seat " + foundSeat.getSeatNumber() + " is already Open.");
                        } else {
                            cancelSeatItem((Bookable) foundSeat);
                            System.out.println("Success: Seat " + foundSeat.getSeatNumber() + " is now Open!");
                        }
                    }

                } else if (choice == 3) {
                    selectedMovieIndex = -1;
                    selectedTimeIndex = -1;
                    selectedScreenIndex = -1;

                } else if (choice == 4) {
                    System.out.println("Thank you for using Ticket Booking System. Goodbye!");
                    running = false;

                } else {
                    System.out.println("Invalid choice. Please enter 1-4.");
                }
            }
        }
    }
}