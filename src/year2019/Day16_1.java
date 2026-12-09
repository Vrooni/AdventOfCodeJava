package year2019;

import java.util.*;

public class Day16_1 {
    public String part1(List<String> lines) {
        String signal = lines.getFirst();
        List<Integer> pattern = List.of(0, 1, 0, -1);

        for (int phase = 0; phase < 100; phase++) {
            StringBuilder newSignal = new StringBuilder();

            for (int i = 0; i < signal.length(); i++) {
                int newDigit = 0;

                List<Integer> patternIndices = getPatternIndices(i, signal.length());
                for (int j = 0; j < signal.length(); j++) {
                    newDigit += Character.getNumericValue(signal.charAt(j)) * pattern.get(patternIndices.get(j));
                }

                String digitStr = String.valueOf(newDigit);
                newSignal.append(digitStr.charAt(digitStr.length() - 1));
            }

            signal = newSignal.toString();
        }

        return signal.substring(0, 8);
    }

    private List<Integer> getPatternIndices(int index, int length) {
        List<Integer> indices = new ArrayList<>(Collections.nCopies(index+1, 0));
        indices.addAll(Collections.nCopies(index+1, 1));
        indices.addAll(Collections.nCopies(index+1, 2));
        indices.addAll(Collections.nCopies(index+1, 3));

        List<Integer> copy = new ArrayList<>(indices);
        while (copy.size()-1 < length) {
            copy.addAll(indices);
        }

        return copy.subList(1, length+1);
    }
}
