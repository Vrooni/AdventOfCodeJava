package year2026;

import java.util.List;

public class Day3_2 {
    public String part2(List<String> map) {
        int squares = 0;
        for (int squareSize = 1; squareSize < map.size(); squareSize++) {
            for (int rotation = 0; rotation < squareSize; rotation++) {

                for (int y = squareSize; y < map.size(); y++) {
                    for (int x = squareSize; x < map.getFirst().length(); x++) {

                        if (map.get(y - squareSize).charAt(x - squareSize + rotation) == '#' &&
                                map.get(y - squareSize + rotation).charAt(x) == '#' &&
                                map.get(y - rotation).charAt(x - squareSize) == '#' &&
                                map.get(y).charAt(x - rotation) == '#'
                        ) {
                            squares++;
                        }
                    }
                }
            }
        }

        return String.valueOf(squares);
    }
}
