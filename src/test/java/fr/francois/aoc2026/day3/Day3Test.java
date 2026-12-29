package fr.francois.aoc2026.day3;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day3Test {
    @Test
    void shouldFindOneSquareInSample() {
        String sample = """
                #...#
                .....
                .....
                .....
                #...#
                """;
        assertEquals(1, new FoggyForest().countSquares(sample));
    }

    @Test
    void shouldFindTwoSquaresInSample() {
        String sample = """
                #..#
                .##.
                .##.
                #..#
                """;
        assertEquals(2, new FoggyForest().countSquares(sample));
    }

    @Test
    void shouldFind5SquaresInSample() {
        String sample = """
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                """;
        assertEquals(5, new FoggyForest().countSquares(sample));
    }

    @Test
    void shouldFindCorrectNumberOfSquaresInInput() throws IOException {
        try (InputStream in = Day3Test.class.getClassLoader().getResourceAsStream("day3_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day3_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(283, new FoggyForest().countSquares(input));
        }
    }

    @Test
    void shouldFindOneRotatedSquareInSample() {
        String sample = """
                .#...
                ....#
                .....
                #....
                ...#.
                """;
        assertEquals(1, new FoggyForest().countRotatedSquares(sample));
    }

    @Test
    void shouldFind6RotatedSquaresInSample() {
        String sample = """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
                """;
        assertEquals(6, new FoggyForest().countRotatedSquares(sample));
    }

    @Test
    void shouldFindCorrectNumberOfRotatedSquaresInInput() throws IOException {
        try (InputStream in = Day3Test.class.getClassLoader().getResourceAsStream("day3_input.txt")) {
            if (in == null) {
                throw new IllegalArgumentException("Ressource introuvable : day3_input.txt");
            }
            String input = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(947, new FoggyForest().countRotatedSquares(input));
        }
    }
}
