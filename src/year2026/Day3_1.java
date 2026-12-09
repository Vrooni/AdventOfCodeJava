package year2026;

import java.util.List;

public class Day3_1 {
    public String part1(List<String> map) {
        int squares = 0;
        for (int squareSize = 1; squareSize < map.size(); squareSize++) {

            for (int y = squareSize; y < map.size(); y++) {
                for (int x = squareSize; x < map.getFirst().length(); x++) {

                    if (map.get(y - squareSize).charAt(x - squareSize) == '#' &&
                            map.get(y - squareSize).charAt(x) == '#' &&
                            map.get(y).charAt(x - squareSize) == '#' &&
                            map.get(y).charAt(x) == '#'
                    ) {
                        squares++;
                    }
                }
            }
        }

        return String.valueOf(squares);
    }
}
