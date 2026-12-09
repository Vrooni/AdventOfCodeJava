package year2019;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Day12_2 {
    private static class Coordinate {
        private int x;
        private int y;
        private int z;

        public Coordinate(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    private record Moon(Coordinate position, Coordinate velocity) {}

    public String part2(List<String> input) {
        List<Moon> moons = readInput(input);
        List<Integer> xInitial = moons.stream().map(moon -> moon.position.x).toList();
        List<Integer> yInitial = moons.stream().map(moon -> moon.position.y).toList();
        List<Integer> zInitial = moons.stream().map(moon -> moon.position.z).toList();
        int xCycle = 0;
        int yCycle = 0;
        int zCycle = 0;

        for (int i = 0; true; i++) {
            calculateVelocity(moons);
            move(moons);

            if (xCycle == 0
                    && moons.stream().allMatch(moon -> moon.velocity.x == 0)
                    && xInitial.equals(moons.stream().map(moon -> moon.position.x).toList())) {
                xCycle = i+1;
            }

            if (yCycle == 0
                    && moons.stream().allMatch(moon -> moon.velocity.y == 0)
                    && yInitial.equals(moons.stream().map(moon -> moon.position.y).toList())) {
                yCycle = i+1;
            }

            if (zCycle == 0
                    && moons.stream().allMatch(moon -> moon.velocity.z == 0)
                    && zInitial.equals(moons.stream().map(moon -> moon.position.z).toList())) {
                zCycle = i+1;
            }

            if (xCycle != 0 && yCycle != 0 && zCycle != 0) {
                break;
            }
        }

        return String.valueOf(lcm(List.of((long) xCycle, (long) yCycle, (long) zCycle)));
    }

    private List<Moon> readInput(List<String> input) {
        List<Moon> moons = new ArrayList<>();

        for (String line : input) {
            Pattern pattern = Pattern.compile("<x=(-?\\d+), y=(-?\\d+), z=(-?\\d+)>");
            Matcher matcher = pattern.matcher(line);

            if (matcher.find()) {
                int x = Integer.parseInt(matcher.group(1));
                int y = Integer.parseInt(matcher.group(2));
                int z = Integer.parseInt(matcher.group(3));

                moons.add(new Moon(new Coordinate(x, y, z), new Coordinate(0, 0, 0)));
            }
        }

        return moons;
    }


    private void calculateVelocity(List<Moon> moons) {
        for (int j = 0; j < moons.size(); j++) {
            for (int k = j+1; k < moons.size(); k++) {
                Moon moon1 = moons.get(j);
                Moon moon2 = moons.get(k);

                int diffX = moon2.position.x - moon1.position.x;
                if (diffX > 0) {
                    moon1.velocity.x += 1;
                    moon2.velocity.x -= 1;
                } else if (diffX < 0) {
                    moon1.velocity.x -= 1;
                    moon2.velocity.x += 1;
                }

                int diffY = moon2.position.y - moon1.position.y;
                if (diffY > 0) {
                    moon1.velocity.y += 1;
                    moon2.velocity.y -= 1;
                } else if (diffY < 0) {
                    moon1.velocity.y -= 1;
                    moon2.velocity.y += 1;
                }

                int diffZ = moon2.position.z - moon1.position.z;
                if (diffZ > 0) {
                    moon1.velocity.z += 1;
                    moon2.velocity.z -= 1;
                } else if (diffZ < 0) {
                    moon1.velocity.z -= 1;
                    moon2.velocity.z += 1;
                }
            }
        }
    }

    private void move(List<Moon> moons) {
        for (Moon moon : moons) {
            moon.position.x += moon.velocity.x;
            moon.position.y += moon.velocity.y;
            moon.position.z += moon.velocity.z;
        }
    }

    private long lcm(List<Long> numbers) {
        List<List<Long>> factorials = numbers.stream().map(this::factors).toList();
        Set<Long> uniqueFactors = factorials.stream().flatMap(Collection::stream).collect(Collectors.toSet());

        long result = 1;
        for (long uniqueFactor : uniqueFactors) {
            long maxAppears = factorials
                    .stream()
                    .mapToLong(factors -> factors
                            .stream()
                            .filter(number -> number == uniqueFactor)
                            .count())
                    .max().getAsLong();

            result = (long) (result * Math.pow(uniqueFactor, maxAppears));
        }

        return result;
    }

    private List<Long> factors(long n) {
        List<Long> factors = new ArrayList<>();

        Queue<Long> remaining = new LinkedList<>();
        remaining.add(n);

        while (!remaining.isEmpty()) {
            long number = remaining.poll();
            if (number == 1) {
                continue;
            }

            for (long i = 2; i <= n; i++) {
                if (number % i == 0) {
                    factors.add(i);
                    remaining.add(number / i);
                    break;
                }
            }
        }

        return factors;
    }
}
