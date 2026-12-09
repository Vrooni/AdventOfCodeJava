package year2019;

import java.util.*;

public class Day14_2 {
    private record Chemical(int quantity, String name) {}
    private record Reaction(List<Chemical> inputs, Chemical output) {}

    public String part2(List<String> lines) {
        Map<String, Reaction> reactions = readInput(lines);
        double ores = 0.0;

        Map<String, Double> queue = new HashMap<>();
        queue.put("FUEL", 1.0);

        while (!queue.isEmpty()) {
            String name = queue.keySet().stream().toList().getFirst();
            double quantity = queue.remove(name);

            if (name.equals("ORE")) {
                ores += quantity;
                continue;
            }

            Reaction reaction = reactions.get(name);
            double times = quantity / reaction.output.quantity;

            for (Chemical input : reaction.inputs) {
                queue.put(input.name, input.quantity * times + queue.getOrDefault(input.name, 0.0));
            }
        }

        int fuels = (int) Math.floor(1000000000000L/ores);
        return String.valueOf(fuels);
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
