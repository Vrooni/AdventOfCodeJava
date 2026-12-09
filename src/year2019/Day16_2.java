package year2019;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Day16_2 {
    public String part2(List<String> lines) {
        String signal = lines.getFirst();
        signal = signal.repeat(10000);

        int offset = Integer.parseInt(signal.substring(0, 7));
        // The offset is in the second half of the signal.
        // The second half of the new signal each only needs the second half of the signal before.
        // And easier. The result for the i. digit is the sum of the digit with the elements after it, then % 10.
        // So we only need the digits after the offset.
        // e.g for 8 digit signal:
        // 1. digit:  1  0 -1  0  1  0 -1  0
        // 2. digit:  0  1  1  0  0 -1 -1  0
        // 3. digit:  0  0  1  1  1  0  0  0
        // 4. digit:  0  0  0  1  1  1  1  0
        // ---------- second half ----------
        // 5. digit:  0  0  0  0  1  1  1  1
        // 6. digit:  0  0  0  0  0  1  1  1
        // 7. digit:  0  0  0  0  0  0  1  1
        // 8. digit:  0  0  0  0  0  0  0  1
        // And in other words, the i. digit is the result of the i+1. digit + i. digit.

        signal = signal.substring(offset);
        int[] digits = Arrays.stream(signal.split("")).mapToInt(Integer::parseInt).toArray();

        for (int phase = 0; phase < 100; phase++) {
            for (int i = digits.length-2; i >= 0; i--) {
                digits[i] += digits[i+1];
            }
            for (int i = 0; i < digits.length; i++) {
                digits[i] %= 10;
            }
        }

        return Arrays.stream(digits, 0, 8)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining());
    }
}
