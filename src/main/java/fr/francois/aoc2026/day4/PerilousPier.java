package fr.francois.aoc2026.day4;

import java.util.Arrays;

public class PerilousPier {
    private static final Character[] COLORS = {'r', 'o', 'y', 'g', 'b', 'v'};

    public boolean prefixMatch(String barcode, String instructions) {
        return match(barcode, instructions, 0);
    }

    private boolean match(String barcode, String instructions, int offset) {
        int instructionsLength = instructions.length();
        for (int i = 0; i < barcode.length(); i++) {
            if (!match(barcode.charAt(i), instructions.charAt((i + offset) % instructionsLength))) {
                return false;
            }
        }
        return true;
    }

    private boolean match(char code, char instruction) {
        return code == instruction || code == '?' || instruction == '?';
    }

    public int leastInstructions(String barcode) {
        for (int instructionsLength = 1; instructionsLength <= 10000 && instructionsLength <= barcode.length(); instructionsLength++) {
            System.out.println("Trying with " + instructionsLength + " instructions");

            if (existInstructions(barcode, instructionsLength)) {
                return instructionsLength;
            }

        }
        throw new RuntimeException("Impossible de trouver une séquence d'instructions pour le code-barres : " + barcode);
    }

    private boolean existInstructions(String barcode, int instructionsLength) {
        char[] instructions = new char[instructionsLength];
        Arrays.fill(instructions, '?');

        int i = 0;
        while(i >= 0 && i < instructionsLength) {
            if (instructions[i] == '?') {
                instructions[i] = COLORS[0];
            }
            else {
                int currentColorIndex = Arrays.asList(COLORS).indexOf(instructions[i]);
                if (currentColorIndex == COLORS.length - 1) {
                    instructions[i] = '?';
                    i--;
                    continue;
                }
                instructions[i] = COLORS[currentColorIndex + 1];
            }

            if (prefixMatch(barcode, new String(instructions))) {
                i++;
            }
            if (i >= instructionsLength) {
                return true;
            }
        }
        return false;
    }

    public int sumOfLeastInstructions(String input) {
        return Arrays.stream(input.split("\n"))
                .mapToInt(this::leastInstructions)
                .sum();
    }
}
