package fr.francois.aoc2026.day1;


import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day1Test {
    @Test
    void emptyIDsListShouldGive1() {
        assertEquals(1L, new DustyShed().getTopThreeIDsMultiplication(List.of()));
    }

    @Test
    void oneIdShouldGiveId() {
        assertEquals(42L, new DustyShed().getTopThreeIDsMultiplication(List.of(42L)));
    }

    @Test
    void twoDifferentIdsShouldGiveMultiplication() {
        assertEquals(42L * 43L, new DustyShed().getTopThreeIDsMultiplication(List.of(42L, 43L)));
    }

    @Test
    void twoIdenticalIdsShouldGiveId() {
        assertEquals(42L, new DustyShed().getTopThreeIDsMultiplication(List.of(42L, 42L)));
    }

    @Test
    void threeDifferentIdsShouldGiveMultiplication() {
        assertEquals(42L * 43L * 44L, new DustyShed().getTopThreeIDsMultiplication(List.of(42L, 43L, 44L)));
    }

    @Test
    void fourDifferentIdsShouldGiveMultiplicationOfTopThree() {
        assertEquals(42L * 43L * 44L, new DustyShed().getTopThreeIDsMultiplication(List.of(42L, 43L, 44L, 45L)));
    }

    @Test
    void tenDifferentIdsShouldGiveMultiplicationOfTopThree() {
        assertEquals(42L * 43L * 44L, new DustyShed().getTopThreeIDsMultiplication(List.of(42L, 43L, 44L, 45L, 44L, 49L, 50L, 51L, 42L, 43L)));
    }

    @Test
    void inputShouldGiveMultiplicationOfTopThree() throws IOException {
        List<Long> ids = getIds();

        assertEquals(164978112L, new DustyShed().getTopThreeIDsMultiplication(ids));
    }

    @Test
    void inputShouldGiveMultiplicationOfLeastThree() throws IOException {
        List<Long> ids = getIds();
        assertEquals(115458408L, new DustyShed().getLeastThreeIDsMultiplication(ids));
    }

    private static @NonNull List<Long> getIds() throws IOException {
        InputStream inputStream = Day1Test.class.getClassLoader().getResourceAsStream("day2_input.txt");
        InputStreamReader streamReader = new InputStreamReader(inputStream);
        BufferedReader reader = new BufferedReader(streamReader);

        List<Long> ids = new ArrayList<>();
        for (String line; (line = reader.readLine()) != null; ) {
            ids.add(Long.parseLong(line));
        }
        reader.close();
        return ids;
    }
}
