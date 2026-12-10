package year2026;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5_1 {
    public String part1(List<String> input) {
        String[] buttons = input.getFirst().split(" ");

        Set<Integer> numbers = new HashSet<>();
        for (String button1 : buttons) {
            int number = push(button1, 0);

            for (String button2 : buttons) {
                int newNumber = push(button2, number);

                for (String button3 : buttons) {
                    numbers.add(push(button3, newNumber));
                }
            }
        }

        return String.valueOf(numbers.stream().mapToInt(i -> i).sum());
    }

    private int push(String button, int number) {
        if (button.contains("*")) {
            return number * Character.getNumericValue(button.charAt(2));
        } else if (button.contains("/")) {
            return number / Character.getNumericValue(button.charAt(2));
        } else if (button.contains("->")) {
            return Integer.parseInt(String.valueOf(number).replace(button.charAt(1), button.charAt(4)));
        } else if (button.contains("oct")) {
            return Integer.parseInt(Integer.toOctalString(number));
        } else if (button.contains("bksp")) {
            return number / 10;
        } else {
            return Integer.parseInt(String.valueOf(number) + button.charAt(1));
        }
    }
}
