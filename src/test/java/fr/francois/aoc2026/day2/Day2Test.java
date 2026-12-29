package fr.francois.aoc2026.day2;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day2Test {
    @Test
    void sameWayPointIs6() {
        assertEquals(6L, new FulminatingFarmland().getDistance("r", "r"));
    }

    @Test
    void redToOrangeIs1() {
        assertEquals(1L, new FulminatingFarmland().getDistance("r", "o"));
    }

    @Test
    void violetToRedIsOne() {
        assertEquals(1L, new FulminatingFarmland().getDistance("v", "r"));
    }

    @Test
    void sampleDistanceIsCorrect() {
        assertEquals(16L, new FulminatingFarmland().getProgramDistance("obbvb"));
        assertEquals(11L, new FulminatingFarmland().getProgramDistance("roygbv"));
        assertEquals(30L, new FulminatingFarmland().getProgramDistance("vbgyor"));
        assertEquals(35L, new FulminatingFarmland().getProgramDistance("vvvvvv"));
    }

    @Test
    void inputDistanceIsCorrect() throws IOException {
        try (InputStream in = Day2Test.class.getClassLoader().getResourceAsStream("day2_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day2_input.txt");
            }
            String programme = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(3225L, new FulminatingFarmland().getProgramDistance(programme));
        }
    }

    @Test
    void sampleRearrangedDistanceIsCorrect() {
        assertEquals("rrbbyy", new FulminatingFarmland().getRearrangedProgram("rybryb"));
        assertEquals("rvvvbg", new FulminatingFarmland().getRearrangedProgram("vrvbvg"));

        assertEquals(32L, new FulminatingFarmland().getProgramDistance(new FulminatingFarmland().getRearrangedProgram("rybryb")));
        assertEquals(55L, new FulminatingFarmland().getProgramDistance(new FulminatingFarmland().getRearrangedProgram("groovyyoyo")));
        assertEquals(103L, new FulminatingFarmland().getProgramDistance(new FulminatingFarmland().getRearrangedProgram("roygbvroygbvroygbv")));
    }

    @Test
    void inputRearrangedDistanceIsCorrect() throws IOException {
        try (InputStream in = Day2Test.class.getClassLoader().getResourceAsStream("day2_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day2_input.txt");
            }
            String programme = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(5455L, new FulminatingFarmland().getProgramDistance(new FulminatingFarmland().getRearrangedProgram(programme)));
        }
    }
}
