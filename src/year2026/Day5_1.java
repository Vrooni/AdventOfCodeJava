package year2026;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5_1 {
    public String part1(List<String> input) {
        String[] buttons = input.getFirst().split(" ");

        Set<Integer> numbers = new HashSet<>();
        for (int i = 0; i < buttons.length; i++) {
            int number = push(buttons[i], 0);

            for (int j = 0; j < buttons.length; j++) {
                int newNumber = push(buttons[j], number);

                for (int k = 0; k < buttons.length; k++) {
                    numbers.add(push(buttons[k], newNumber));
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
