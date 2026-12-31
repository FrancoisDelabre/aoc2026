package fr.francois.aoc2026.day5;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day5Test {
    @Test
    void noActionShouldDisplay0() {
        assertEquals("0", new FancyMicrowave().getDisplay());
    }

    @Test
    void shouldReplaceValueIfZero() {
        FancyMicrowave factory = new FancyMicrowave();
        factory.press("[9]");
        assertEquals("9", factory.getDisplay());
    }

    @Test
    void shouldAppendValueIfNotZero() {
        FancyMicrowave factory = new FancyMicrowave();
        factory.press("[9]");
        factory.press("[8]");
        assertEquals("98", factory.getDisplay());
    }

    @Test
    void shouldMultiplyValue() {
        FancyMicrowave factory = new FancyMicrowave();
        factory.press("[9]");
        factory.press("[*8]");
        assertEquals("72", factory.getDisplay());
    }

    @Test
    void shouldDivideValue() {
        FancyMicrowave factory = new FancyMicrowave();
        factory.press("[118]");
        factory.press("[/7]");
        assertEquals("16", factory.getDisplay());
    }

    @Test
    void shouldReplaceNumber() {
        FancyMicrowave factory = new FancyMicrowave();
        factory.press("[101]");
        factory.press("[1->8]");
        assertEquals("808", factory.getDisplay());
    }

    @Test
    void shouldTransformToOctal() {
        FancyMicrowave factory = new FancyMicrowave();
        factory.press("[123]");
        factory.press("[oct]");
        assertEquals("173", factory.getDisplay());

        factory.press("[oct]");
        assertEquals("255", factory.getDisplay());
    }

    @Test
    void shouldDeleteLastDigit() {
        FancyMicrowave factory = new FancyMicrowave();
        factory.press("[26]");
        factory.press("[bksp]");
        assertEquals("2", factory.getDisplay());

        factory.press("[bksp]");
        assertEquals("0", factory.getDisplay());

        factory.press("[bksp]");
        assertEquals("0", factory.getDisplay());
    }

    @Test
    void shouldGiveSumOfAllReachableNumbersFromSample() {
        String buttons = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        int maxButtonPresses = 3;
        assertEquals(4268L, new RhythmicFactory().getSumOfAllReachableNumbers(buttons, maxButtonPresses));
    }

    @Test
    void shouldGiveSumOfAllReachableNumbersFromInput() throws IOException {
        try (InputStream in = Day5Test.class.getClassLoader().getResourceAsStream("day5_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day5_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(26346L, new RhythmicFactory().getSumOfAllReachableNumbers(input, 3));
        }
    }

    @Test
    void shouldGiveSumOfAllReachableNumbersFromSamplePart2() {
        String buttons = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        assertEquals(35332647L, new RhythmicFactory().sumOfAllReachableNumbers(buttons));
    }

    @Test
    void shouldGiveSumOfAllReachableNumbersFromInputPart2() throws IOException {
        try (InputStream in = Day5Test.class.getClassLoader().getResourceAsStream("day5_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day5_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(39894698L, new RhythmicFactory().sumOfAllReachableNumbers(input));
        }
    }

}
