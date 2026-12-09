package year2026;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Day1_1 {
    private record Count (int value, long occurrence) {}

    public String part1(List<String> lines) {
        List<Integer> ids = lines.stream().mapToInt(Integer::parseInt).boxed().toList();
        List<Count> counts = ids.stream()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
                .entrySet().stream()
                .map(entry -> new Count(entry.getKey(), entry.getValue()))
                .toList();

        counts = new ArrayList<>(counts);
        counts.sort(Comparator.comparing(Count::occurrence, Comparator.reverseOrder()));

        return String.valueOf(counts.get(0).value * counts.get(1).value * counts.get(2).value);
    }
}
