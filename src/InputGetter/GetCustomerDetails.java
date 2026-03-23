package InputGetter;

import HashMap.MyHashMap;
import Model.Customer;
import Repository.Repository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class GetCustomerDetails {
    static int cnt = 1;
    static Scanner sc = new Scanner(System.in);
    Validate v = new Validate();
    static MyHashMap<String, Customer> CustomerMap = Repository.getInstance().getCustomerMap();

    static List<Predicate<String>> validatorFunctions = List.of(
            s -> s.matches("^[A-Za-z\\s]{2,50}$"),
            s -> s.matches("^(07[0-9]{8}|\\+94[1-9][0-9]{8})$"),
            s -> s.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"),
            Validate::validateDistrict,
            s -> s.matches("^(1[8-9]|[2-9][0-9]|1[01][0-9]|120)$")
    );

    static List<String> errorMessages = List.of(
            "Invalid Customer name!",
            "Invalid Mobile number!",
            "Invalid email Id!",
            "Invalid District!",
            "Invalid Age!"
    );

    static List<Function<String, ?>> parsers = List.of(
            s -> s,
            s -> s,
            s -> s,
            s -> s,
            Integer::parseInt
    );

    static List<String> prompts = List.of(
            "Enter Customer name >> ",
            "Enter Mobile number >> ",
            "Enter email Id >> ",
            "Enter District >> ",
            "Enter Age >> "
    );

    public static void enterSingleEntry() {
        Customer c = new Customer();

        List<Consumer<Object>> setters = List.of (
                obj -> c.setCustomerName((String) obj),
                obj -> c.setMobileNumber((String) obj),
                obj -> c.setEmail((String) obj),
                obj -> c.setDistrict((String) obj),
                obj -> c.setAge((Integer) obj)
        );

        c.setCustomerId("C"+cnt);
        for(int i = 0; i < 5; i++) {
            setters.get(i).accept(
                    parsers.get(i).apply(
                            Validate.promptUntilValid(
                                    sc,
                                    prompts.get(i),
                                    validatorFunctions.get(i),
                                    errorMessages.get(i)
                            )
                    )
            );
        }

        // Process Customer Object c
        CustomerMap.put(c.getCustomerId(), c);

        System.out.println("Customer successfully Registered: "+c.getCustomerId());
        cnt++;
    }
}


