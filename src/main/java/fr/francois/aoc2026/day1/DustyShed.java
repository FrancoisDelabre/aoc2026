package fr.francois.aoc2026.day1;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DustyShed {

    public long getTopThreeIDsMultiplication(List<Long> ids) {
        return getTopThreeIdsMultiplication(ids, Map.Entry.<Long, Long>comparingByValue().reversed());
    }

    public long getLeastThreeIDsMultiplication(List<Long> ids) {
        return getTopThreeIdsMultiplication(ids, Map.Entry.comparingByValue());
    }

    private long getTopThreeIdsMultiplication(List<Long> ids, Comparator<? super Map.Entry<Long, Long>> comparator) {
        Map<Long, Long> idsCount = ids.stream()
                .collect(Collectors.groupingBy(id -> id, Collectors.counting()));
        return idsCount.entrySet().stream()
                .sorted(comparator)
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }
}
