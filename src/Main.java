import Display.DisplayAll;
import InputGetter.WaitingQueueHandler;
import InputGetter.*;

import java.util.Scanner;

import static InputGetter.DisplayAll.displayAllMenu;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Instantiate handlers that hold state or will be reused
        WaitingQueueHandler waitingQueueHandler = new WaitingQueueHandler();

        while (true) {
            System.out.println("===== BUS RESERVATION SYSTEM =====");
            System.out.println("1. Register Customer");
            System.out.println("2. Register Bus");
            System.out.println("3. Search (Buses or Customer or Reservation)");
            System.out.println("4. Reserve a Seat");
            System.out.println("5. Cancel a Reservation");
            System.out.println("6. Request Seat Change");
            System.out.println("7. Display All (Reservations or Customers or Busses)");
            System.out.println("8. Sort Reservation (by Age or Name)");
            System.out.println("9. Check seat queue update");  // check seat availability
            System.out.println("10. Exit");
            System.out.print("Select an option: ");

            String input = sc.nextLine().trim();
            int option;

            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 10.");
                System.out.println();
                continue;
            }

            switch (option) {
                case 1: // Done!
                    System.out.println("Register Customer selected");
                    GetCustomerDetails.enterSingleEntry();
                    break;

                case 2: // Done!
                    System.out.println("Register Bus selected");
                    GetBusDetails.enterSingleEntry();
                    break;

                case 3: // Done!
                    System.out.println("Search selected");
                    new SearchMenu().showSearchMenu();
                    break;

                case 4:
                    System.out.println("Reserve a Seat selected");
                    new GetReservationDetails().enterSingleEntry();
                    break;

                case 5:
                    System.out.println("Cancel a Reservation selected");
                    CancelReservation.processCancellation();
                    break;

                case 6:
                    System.out.println("Request Seat Change selected");
                    new SeatChangeRequest().getSeatChangeRequest();
                    break;

                case 7: // Done!
                    System.out.println("Display All selected");
                    displayAllMenu(sc);
                    break;

                case 8: // Done!
                    System.out.println("Sort Reservation selected");
                    SortReservationsSubMenu.showSortMenu(sc);
                    break;

                case 9:
                    System.out.println("Check seat queue update selected");
                    waitingQueueHandler.processWaitingQueueForSeat();
                    break;

                case 10: // Done!
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default: // Done!
                    System.out.println("Invalid option! Please enter a number between 1 and 10.");
                    break;
            }

            System.out.println(); // blank line for readability before next menu print
        }
    }
}