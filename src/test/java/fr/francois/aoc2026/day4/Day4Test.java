package fr.francois.aoc2026.day4;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Day4Test {
    @Test
    void shouldMatch() {
        assertTrue(new PerilousPier().prefixMatch("rgbrgbrgbr", "rgb"));
        assertTrue(new PerilousPier().prefixMatch("?rv", "vr"));
    }

    @Test
    void shouldHaveAtLeast2Instructions() {
        assertEquals(2, new PerilousPier().leastInstructions("?rv"));
    }

    @Test
    void shouldHaveAtLeast3Instructions() {
        assertEquals(3, new PerilousPier().leastInstructions("rgbrgbrgbr"));
    }

    @Test
    void shouldHaveAtLeast5Instructions() {
        assertEquals(5, new PerilousPier().leastInstructions("o??v???y"));
    }

    @Test
    void shouldFindLeastSumForInputPart1() throws IOException {
        try (InputStream in = Day4Test.class.getClassLoader().getResourceAsStream("day4_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day4_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(7960, new PerilousPier().sumOfLeastInstructions(input));
        }
    }

    @Test
    void shouldFindLeastInstructionsForSamplePart2() {
        assertEquals(16, new PerilousPier().leastInstructions("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r"));
    }

    @Test
    void shouldFindLeastSumForInputPart2() throws IOException {
        try (InputStream in = Day4Test.class.getClassLoader().getResourceAsStream("day4_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day4_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(1681, new PerilousPier().leastInstructions(input.replaceAll("\\n", "")));
        }
    }
}
