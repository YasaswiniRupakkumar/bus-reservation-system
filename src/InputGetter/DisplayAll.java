package InputGetter;

import java.util.Scanner;

public class DisplayAll {

    public static void displayAllMenu(Scanner sc) {
        while(true) {
            System.out.println("Display Options:");
            System.out.println("1. All Buses");
            System.out.println("2. All Customers");
            System.out.println("3. All Reservations");
            System.out.println("4. Return to Main menu");
            System.out.print("Select display option: ");
            String input = sc.nextLine().trim();

            switch (input) {
                case "1":
                    Display.DisplayAll.displayAllBuses();
                    break;
                case "2":
                    Display.DisplayAll.displayAllCustomers();
                    break;
                case "3":
                    Display.DisplayAll.displayAllReservations();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid option selected for display.");
                    break;
            }
        }
    }
}
