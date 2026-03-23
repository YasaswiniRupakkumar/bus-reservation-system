package InputGetter;

import java.util.Scanner;

import Search.*;

public class SearchMenu {
    Scanner sc = new Scanner(System.in);

    public void showSearchMenu() {
        while (true) {
            System.out.println("\n=== Search Menu ===");
            System.out.println("1. Search Bus by Route");
            System.out.println("2. Search Bus by ID");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Search Reservation by ID");
            System.out.println("5. Return to Main Menu");
            System.out.print("Select an option: ");

            String input = sc.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number 1-5.");
                continue;
            }

            switch (choice) {
                case 1:
                    searchBusByRoute();
                    break;
                case 2:
                    searchBusById();
                    break;
                case 3:
                    searchCustomerById();
                    break;
                case 4:
                    searchReservationById();
                    break;
                case 5:
                    return; // Exit submenu back to main menu
                default:
                    System.out.println("Invalid choice! Please enter a number 1-5.");
            }
        }
    }

    private void searchBusByRoute() {
        SearchBus searchBusHandler = new SearchBus();
        searchBusHandler.enterRouteDetails();
    }

    private void searchBusById() {
        System.out.print("Enter Bus ID >> ");
        String busId = sc.nextLine().trim();
        Search.searchBusById(busId);
    }

    private void searchCustomerById() {
        System.out.print("Enter Customer ID >> ");
        String custId = sc.nextLine().trim();
        Search.searchCustomerById(custId);
    }

    private void searchReservationById() {
        System.out.print("Enter Reservation ID >> ");
        String resId = sc.nextLine().trim();
        Search.searchReservationById(resId);
    }
}
