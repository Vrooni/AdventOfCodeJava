package year2019;

import java.util.*;

public class Day15_1 {
    private enum Tile { WALL, EMPTY, SYSTEM }
    private record History(Position position, int back) {}
    private record Position(int x, int y) {
        public Position up() {
            return new Position(x, y - 1);
        }
        public Position down() {
            return new Position(x, y + 1);
        }
        public Position left() {
            return new Position(x - 1, y);
        }
        public Position right() {
            return new Position(x + 1, y);
        }
    }
    private record State(Position position, int steps) implements Comparable<State> {
        @Override
        public int compareTo(State other) {
            return Integer.compare(this.steps, other.steps);
        }
    }

    int i = 0;
    int relativeBase = 0;
    private long output = -1;

    public String part1(List<String> lines) {
        List<Long> program = new ArrayList<>(Arrays.stream(lines.getFirst().split(","))
                .map(Long::parseLong)
                .toList());

        Map<Position, Tile> map = exploreMap(program);

        Position system = map.entrySet().stream()
                .filter(entry -> entry.getValue() == Tile.SYSTEM)
                .findFirst().orElseThrow().getKey();

        Queue<State> queue = new PriorityQueue<>();
        Set<Position> visited = new HashSet<>();

        queue.add(new State(new Position(0, 0), 0));
        visited.add(new Position(0, 0));

        while (!queue.isEmpty()) {
            State current = queue.poll();
            Position pos = current.position;
            int steps = current.steps;

            if (pos.equals(system)) {
                return String.valueOf(steps);
            }

            List<Position> neighbours = List.of(pos.up(), pos.down(), pos.left(), pos.right());
            for (Position neighbour : neighbours) {
                if (!visited.contains(neighbour) && map.containsKey(neighbour) && map.get(neighbour) != Tile.WALL) {
                    queue.add(new State(neighbour, steps+1));
                    visited.add(neighbour);
                }
            }
        }

        throw new RuntimeException("Shortest path to system not found");
    }

    private Map<Position, Tile> exploreMap(List<Long> program) {
        Position currentPosition = new Position(0, 0);
        List<History> history = new LinkedList<>();

        Map<Position, Tile> map = new HashMap<>();
        map.put(currentPosition, Tile.EMPTY);

        while (true) {
            int input;
            Position prev;

            // move up
            if (!map.containsKey(currentPosition.up())) {
                input = 1;
                prev = currentPosition;
                currentPosition = currentPosition.up();
                history.add(new History(prev, 2));
            }
            // move down
            else if (!map.containsKey(currentPosition.down())) {
                input = 2;
                prev = currentPosition;
                currentPosition = currentPosition.down();
                history.add(new History(prev, 1));
            }
            // move left
            else if (!map.containsKey(currentPosition.left())) {
                input = 3;
                prev = currentPosition;
                currentPosition = currentPosition.left();
                history.add(new History(prev, 4));
            }
            // move right
            else if (!map.containsKey(currentPosition.right())) {
                input = 4;
                prev = currentPosition;
                currentPosition = currentPosition.right();
                history.add(new History(prev, 3));
            }
            // move back
            else {
                if (history.isEmpty()) {
                    break;
                }
                History before = history.removeLast();
                input = before.back;
                prev = currentPosition;
                currentPosition = before.position;
            }

            runProgram(program, input);

            if (output == 0) {
                map.put(currentPosition, Tile.WALL);
                currentPosition = prev;
                history.removeLast();
            } else if (output == 1) {
                map.put(currentPosition, Tile.EMPTY);
            } else if (output == 2) {
                map.put(currentPosition, Tile.SYSTEM);
            } else {
                throw new RuntimeException("Unexpected output: " + output);
            }
        }

        return map;
    }

    private void runProgram(List<Long> program, int input) {
        while (i >= 0) {
            String mode = pad(Long.toString(program.get(i)));

            int opcode = Integer.parseInt(mode.substring(3));
            int mode1 = Character.getNumericValue(mode.charAt(2));
            int mode2 = Character.getNumericValue(mode.charAt(1));
            int mode3 = Character.getNumericValue(mode.charAt(0));

            switch (opcode) {
                case 1 -> i = add(program, relativeBase, i, mode1, mode2, mode3);
                case 2 -> i = mul(program, relativeBase, i, mode1, mode2, mode3);
                case 3 -> i = set(program, relativeBase, i, mode1, input);
                case 4 -> { i = print(program, relativeBase, i, mode1); return; }
                case 5 -> i = jumpIfTrue(program, relativeBase, i, mode1, mode2);
                case 6 -> i = jumpIfFalse(program, relativeBase, i, mode1, mode2);
                case 7 -> i = less(program, relativeBase, i, mode1, mode2, mode3);
                case 8 -> i = equals(program, relativeBase, i, mode1, mode2, mode3);
                case 9 -> { relativeBase = increaseRB(program, relativeBase, i, mode1); i += 2; }
                case 99 -> { return; }
                default -> throw new RuntimeException("unknown opcode");
            }
        }
    }

    private int add(List<Long> program, int relativeBase, int i, int mode1, int mode2, int mode3) {
        long param1 = getParam(program, mode1, i+1, relativeBase);
        long param2 = getParam(program, mode2, i+2, relativeBase);
        int index = getIndex(program, mode3, i+3, relativeBase);

        setValue(program, index, param1 + param2);
        return i+4;
    }

    private int mul(List<Long> program, int relativeBase, int i, int mode1, int mode2, int mode3) {
        long param1 = getParam(program, mode1, i+1, relativeBase);
        long param2 = getParam(program, mode2, i+2, relativeBase);
        int index = getIndex(program, mode3, i+3, relativeBase);

        setValue(program, index, param1 * param2);
        return i + 4;
    }

    private int set(List<Long> program, int relativeBase, int i, int mode1, int input) {
        int index = getIndex(program, mode1, i+1, relativeBase);
        setValue(program, index, input);
        return i + 2;
    }

    private int print(List<Long> program, int relativeBase, int i, int mode1) {
        output = getParam(program, mode1, i+1, relativeBase);
        return i + 2;
    }

    private int jumpIfTrue(List<Long> program, int relativeBase, int i, int mode1, int mode2) {
        long param1 = getParam(program, mode1, i+1, relativeBase);
        long param2 = getParam(program, mode2, i+2, relativeBase);

        if (param1 != 0) {
            return (int) param2;
        } else {
            return i + 3;
        }
    }

    private int jumpIfFalse(List<Long> program, int relativeBase, int i, int mode1, int mode2) {
        long param1 = getParam(program, mode1, i+1, relativeBase);
        long param2 = getParam(program, mode2, i+2, relativeBase);
        if (param1 == 0) {
            return (int) param2;
        } else {
            return i + 3;
        }
    }

    private int less(List<Long> program, int relativeBase, int i, int mode1, int mode2, int mode3) {
        long param1 = getParam(program, mode1, i+1, relativeBase);
        long param2 = getParam(program, mode2, i+2, relativeBase);
        int index = getIndex(program, mode3, i+3, relativeBase);

        setValue(program, index, param1 < param2 ? 1 : 0);
        return i + 4;
    }

    private int equals(List<Long> program, int relativeBase, int i, int mode1, int mode2, int mode3) {
        long param1 = getParam(program, mode1, i+1, relativeBase);
        long param2 = getParam(program, mode2, i+2, relativeBase);
        int index = getIndex(program, mode3, i+3, relativeBase);

        setValue(program, index, param1 == param2 ? 1 : 0);
        return i + 4;
    }

    private int increaseRB(List<Long> program, int relativeBase, int i, int mode1) {
        long param1 = getParam(program, mode1, i+1, relativeBase);
        return (int) (relativeBase + param1);
    }

    private long getValue(List<Long> program, long i) {
        if (i >= program.size()) {
            return 0;
        }

        return program.get((int) i);
    }

    private void setValue(List<Long> program, long i, long value) {
        for (int j = program.size(); j <= i; j++) {
            program.add(0L);
        }

        program.set((int) i, value);
    }

    private long getParam(List<Long> program, int mode, int i, long relativeBase) {
        long value = getValue(program, i);

        return switch (mode) {
            case 0 -> getValue(program, value);
            case 1 -> value;
            case 2 -> getValue(program, relativeBase + value);
            default -> throw new RuntimeException("unknown mode");
        };
    }

    private int getIndex(List<Long> program, int mode, int i, long relativeBase) {
        int value = (int) getValue(program, i);

        return switch (mode) {
            case 0 -> value;
            case 2 -> (int) relativeBase + value;
            default -> throw new RuntimeException("unknown mode");
        };
    }

    private String pad(String s) {
        StringBuilder sBuilder = new StringBuilder(s);

        while (sBuilder.length() < 5) {
            sBuilder.insert(0, "0");
        }

        return sBuilder.toString();
    }
}
