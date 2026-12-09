package year2019;

import java.util.*;

public class Day14_1 {
    private record Chemical(int quantity, String name) {}
    private record Reaction(List<Chemical> inputs, Chemical output) {}

    public String part1(List<String> lines) {
        Map<String, Reaction> reactions = readInput(lines);

        Map<String, Integer> queue = new HashMap<>();
        Map<String, Integer> remainingChemicals = new HashMap<>();

        queue.put("FUEL", 1);
        int ores = 0;

        while (!queue.isEmpty()) {
            String name = queue.keySet().stream().toList().getFirst();
            int quantity = queue.remove(name);

            if (name.equals("ORE")) {
                ores += quantity;
                continue;
            }

            int remaining = remainingChemicals.getOrDefault(name, 0);
            if (remaining < quantity) {
                quantity -= remaining;
                remaining = 0;
            } else {
                remaining -= quantity;
                remainingChemicals.put(name, remaining);
                continue;
            }

            Reaction reaction = reactions.get(name);
            int times = (int) Math.ceil((double) quantity / reaction.output.quantity);
            remaining += times * reaction.output.quantity - quantity;
            remainingChemicals.put(name, remaining);

            for (Chemical input : reaction.inputs) {
                queue.put(input.name, input.quantity * times + queue.getOrDefault(input.name, 0));
            }
        }

        return String.valueOf(ores);
    }

    private static Map<String, Reaction> readInput(List<String> lines) {
        Map<String, Reaction> reactions = new HashMap<>();
        for (String line : lines) {
            String[] splitLine = line.split(" => ");

            List<Chemical> inputs = new ArrayList<>();
            for (String inputStr : splitLine[0].split(", ")) {
                String[] inputStrSplit = inputStr.split(" ");
                Chemical input = new Chemical(Integer.parseInt(inputStrSplit[0]), inputStrSplit[1]);
                inputs.add(input);
            }

            String[] outputStrSplit = splitLine[1].split(" ");
            Chemical output = new Chemical(Integer.parseInt(outputStrSplit[0]), outputStrSplit[1]);

            reactions.put(output.name, new Reaction(inputs, output));
        }
        return reactions;
    }
}
