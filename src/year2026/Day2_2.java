package year2026;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day2_2 {
    public String part2(List<String> lines) {
        String program = lines.getFirst();
        String order = "roygbv";
        StringBuilder waypoints = new StringBuilder(order);

        Map<Character, Integer> toVisit = new HashMap<>(Map.of(
                'r', count(program, "r"),
                'o', count(program, "o"),
                'y', count(program, "y"),
                'g', count(program, "g"),
                'b', count(program, "b"),
                'v', count(program, "v")
        ));
        toVisit.entrySet().removeIf(entry -> entry.getValue() == 0);


        int position = 0;
        while (!toVisit.isEmpty()) {

            if (waypoints.length() <= position + 6) {
                waypoints.append(order);
            }

            for (int step = 6; step > 0; step--) {
                char target = waypoints.charAt(position + step);

                if (toVisit.containsKey(target)) {
                    position = waypoints.toString().indexOf(target, position+1);

                    int remaining = toVisit.get(target) - 1;
                    if (remaining == 0) {
                        toVisit.remove(target);
                    } else {
                        toVisit.put(target, remaining);
                    }

                    break;
                }
            }
        }

        return String.valueOf(position);
    }

    private int count(String str, String search) {
        return str.length() - str.replace(search, "").length();
    }
}
