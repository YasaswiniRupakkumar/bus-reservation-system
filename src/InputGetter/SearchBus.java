package InputGetter;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import Search.*;

public class SearchBus {
    Scanner sc = new Scanner(System.in);

    List<Predicate<String>> validatorFunctions = List.of(
            Validate::validateDistrict,
            Validate::validateDistrict
    );

    List<String> errorMessages = List.of(
            "Invalid Starting Point!",
            "Invalid Ending Point!"
    );

    List<Function<String, String>> parsers = List.of(
            String::trim,
            String::trim
    );

    List<String> prompts = List.of(
            "Enter Starting Point >> ",
            "Enter Ending Point >> "
    );

    public void enterRouteDetails() {
        // Use array or separate variables to store validated inputs
        String[] routePoints = new String[2];

        List<Consumer<String>> setters = List.of(
                s -> routePoints[0] = s,
                s -> routePoints[1] = s
        );

        for (int i = 0; i < 2; i++) {
            String input = Validate.promptUntilValid(sc, prompts.get(i), validatorFunctions.get(i), errorMessages.get(i));
            String parsed = parsers.get(i).apply(input);
            setters.get(i).accept(parsed);
        }

        Search.searchBuses(routePoints[0], routePoints[1]);

    }
}
