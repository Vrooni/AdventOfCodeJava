package year2026;

import java.util.List;

public class Day2_1 {
    public String part1(List<String> lines) {
        String program = lines.getFirst();
        String order = "roygbv";
        String waypoints = order;

        int position = 0;
        for (char target : program.toCharArray()) {

            int newPosition = waypoints.indexOf(target, position+1);
            if (newPosition == -1) {
                waypoints += order;
                newPosition = waypoints.indexOf(target, position+1);
            }

            position = newPosition;
        }

        return String.valueOf(position);
    }
}
