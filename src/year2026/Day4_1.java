package year2026;

import java.util.List;

public class Day4_1 {
    public String part1(List<String> barcodes) {
        int instructions = 0;

        for (String barcode : barcodes) {
            for (int i = 1; i <= barcode.length(); i++) {
                String splitRegex = "(?<=\\G" + ".".repeat(i) + ")";
                String[] sequences = barcode.split(splitRegex);

                boolean same = true;

                for (int j = 0; j < sequences.length-1; j++) {
                    for (int k = 1; k < sequences.length; k++) {
                        String seq1 = sequences[j];
                        String seq2 = sequences[k];

                        if (!equalsIgnoreUnknown(seq1, seq2)) {
                            same = false;
                            break;
                        }
                    }
                }

                if (same) {
                    instructions += i;
                    break;
                }
            }
        }
        

        return String.valueOf(instructions);
    }

    private boolean equalsIgnoreUnknown(String seq1, String seq2) {
        for (int i = 0; i < Math.min(seq1.length(), seq2.length()); i++) {
            if (seq1.charAt(i) != '?' && seq2.charAt(i) != '?' && seq1.charAt(i) != seq2.charAt(i)) {
                return false;
            }
        }

        return true;
    }
}
