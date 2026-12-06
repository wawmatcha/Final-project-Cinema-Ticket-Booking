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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Seat[] seats = {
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

        boolean running = true;

        while (running) {
            System.out.println("\n=== TICKET BOOKING SYSTEM ===");
            System.out.println("1. View Seats");
            System.out.println("2. Book a Seat");
            System.out.println("3. Cancel a Booked Seat");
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

            } else if (choice == 2) {
                System.out.print("Enter seat number to book (e.g., A1, V1): ");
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
                        bookSeatItem((Bookable) foundSeat);
                        System.out.println("Success: Seat " + foundSeat.getSeatNumber() + " is now Booked!");
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter seat number to cancel (e.g., A1, V1): ");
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

            } 
            
            else {
                System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
    }
}