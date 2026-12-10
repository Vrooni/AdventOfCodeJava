package year2026;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5_2 {
    private final Set<Integer> numbers = new HashSet<>();

    public String part2(List<String> input) {
        String[] buttons = input.getFirst().split(" ");
        findNumbers(buttons, 0);
        return String.valueOf(numbers.stream().mapToInt(i -> i).sum());
    }

    private void findNumbers(String[] buttons, int number) {
        for (String button : buttons) {
            int newNumber = push(button, number);

            if (numbers.contains(newNumber) || newNumber == number || newNumber >= 10000) {
                continue;
            }

            numbers.add(newNumber);
            findNumbers(buttons, newNumber);
        }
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
