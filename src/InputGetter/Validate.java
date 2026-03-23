package InputGetter;

import Model.Bus;
import Model.Customer;
import Model.Reservation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

import static Search.Search.*;

public class Validate {

    static List<String> validDistricts = List.of("colombo", "gampaha", "kalutara", "kandy", "matale", "nuwara eliya", "galle", "matara", "hambantota",
            "jaffna", "kilinochchi", "mannar", "vavuniya", "mullaitivu", "trincomalee", "batticaloa", "ampara",
            "kurunegala", "puttalam", "anuradhapura", "polonnaruwa", "badulla", "monaragala", "ratnapura", "kegalle");

    public static String promptUntilValid(Scanner sc, String prompt, Predicate<String> validator, String errorMsg) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            if (validator.test(input)) {
                return input;
            }
            System.out.println(errorMsg);
        }
    }

//    public static boolean validateInput(String input, Predicate<String> validator, String errorMessage) {
//        if(!validator.test(input)) {
//            System.out.println(errorMessage);
//            return false;
//        }
//        return true;
//    }

    // modfy this to isValidDateTime
    public static boolean isValidDateTime(String s) {
        if (s == null) return false;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime inputDateTime = LocalDateTime.parse(s, formatter);
            return inputDateTime.isAfter(LocalDateTime.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean customerIdExists(String s) {
        if(!s.matches("^C[1-9]\\d*$")) {
            return false;
        }
        Customer c = searchCustomerByIdHelper(s, false);
        return c != null;
    }

    public static boolean busIdExists(String s) {
        if(!s.matches("^B[1-9]\\d*$")) {
            return false;
        }
        Bus b = searchBusByIdHelper(s, false);
        return b != null;
    }

    public static boolean reservationIdExists(String s) {
        if(!s.matches("^R[1-9]\\d*$")) {
            return false;
        }
        Reservation r = searchReservationByIdHelper(s, false);
        return r != null;
    }

    public static boolean validateDistrict(String s) {
        return validDistricts.contains(s.toLowerCase());
    }

}
