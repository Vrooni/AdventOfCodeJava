package year2026;

import java.util.List;

public class Day4_2 {
    public String part2(List<String> input) {
        String barcode = String.join("", input);

        for (int i = 1; i <= barcode.length(); i++) {
            if (isSameSequence(barcode, i)) {
                return String.valueOf(i);
            }
        }

        throw new RuntimeException("Couldn't find answer");
    }

    private boolean isSameSequence(String barcode, int length) {
        for (int i = 0; i < length; i++) {
            char known = '?';
            for (int j = i; j < barcode.length(); j += length) {

                char code = barcode.charAt(j);
                if (known == '?' && code != '?') {
                    known = code;
                }

                if (known != '?' && code != '?' && known != code) {
                    return false;
                }
            }
        }

        return true;
    }
}
