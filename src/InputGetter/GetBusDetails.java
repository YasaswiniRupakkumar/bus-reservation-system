package InputGetter;

import HashMap.MyHashMap;
import Model.Bus;
import Repository.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.time.format.DateTimeFormatter;

public class GetBusDetails {
    static int cnt = 1;
    static Scanner sc = new Scanner(System.in);
    static MyHashMap<List<String>, List<Bus>> BusSearchMap = Repository.getInstance().getBusSearchMap();
    static MyHashMap<String, Bus> BusMap = Repository.getInstance().getBusMap();

    static List<Predicate<String>> validatorFunctions = List.of(
            s -> s.matches("\\d+"),
            Validate::validateDistrict,
            Validate::validateDistrict,
            Validate::isValidDateTime,
            s -> s.matches("^\\d+(\\.\\d{2})?$") // make decimal points optional
    );

    static List<String> errorMessages = List.of(
            "Invalid Seat number!",
            "Invalid District!",
            "Invalid District!",
            "Invalid Date Time!",
            "Invalid Fare!"
    );

    static List<Function<String, ?>> parsers = List.of(
            Integer::parseInt,
            s -> s,
            s -> s,
            s -> LocalDateTime.parse(s, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
            Double::parseDouble
    );

    static List<String> prompts = List.of(
            "Enter Total number of seats >> ",
            "Enter  Starting District >> ",
            "Enter Ending District >> ",
            "Enter Starting Time (yyyy-MM-dd HH:mm) >> ",
            "Enter Fare >> "
    );

    public static void enterSingleEntry() {
        Bus b = new Bus();

        List<Consumer<Object>> setters = List.of (
                obj -> b.setTotalSeats((Integer) obj),
                obj -> b.setStartDistrict((String) obj),
                obj -> b.setEndDistrict((String) obj),
                obj -> b.setStartingDateTime((LocalDateTime) obj),
                obj -> b.setFare((Double) obj)
        );

        b.setBusId("B"+cnt);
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

        // Process Bus Object b
        // Always add to BusMap by bus ID
        BusMap.put(b.getBusId(), b);

        // Create the route key (use consistent formatting)
        List<String> routeKey = List.of(b.getStartDistrict().toLowerCase(), b.getEndDistrict().toLowerCase());

        // Check if a list already exists for this route
        List<Bus> existingBusList = BusSearchMap.get(routeKey);

        if (existingBusList != null) {
            existingBusList.add(b);
            // Update the map with the modified list
            BusSearchMap.update(routeKey, existingBusList);
        } else {
            // Create a new list and add the bus
            List<Bus> newBusList = new ArrayList<>();
            newBusList.add(b);
            BusSearchMap.put(routeKey, newBusList);
        }


        System.out.println("Bus successfully Registered: "+b.getBusId());
        cnt++;
    }
}


