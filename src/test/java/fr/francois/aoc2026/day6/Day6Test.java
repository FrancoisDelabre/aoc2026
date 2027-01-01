package fr.francois.aoc2026.day6;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day6Test {

    public static final String SAMPLE_INSTRUCTIONS = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
            """;

    @Test
    void shouldFindSquareCenterFromSample() {
        assertEquals("6", new ObscuredAirfield(SAMPLE_INSTRUCTIONS).findCenter());
    }

    @Test
    void shouldFindSquareCenterFromInput() throws IOException {
        try (InputStream in = Day6Test.class.getClassLoader().getResourceAsStream("day6_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day6_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("827", new ObscuredAirfield(input).findCenter());
        }
    }

    @Test
    void shouldFindCoordinatesForSample() {
        assertEquals("12,22", new ObscuredAirfield(SAMPLE_INSTRUCTIONS)
                .findCoordinates("11,20", "10,22", "12,20", "7"));
    }

    @Test
    void shouldFindCoordinatesForInput() throws IOException {
        try (InputStream in = Day6Test.class.getClassLoader().getResourceAsStream("day6_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day6_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("43,36", new ObscuredAirfield(input)
                    .findCoordinates("47,30", "29,59", "56,35", "2026"));
        }

    }
}
