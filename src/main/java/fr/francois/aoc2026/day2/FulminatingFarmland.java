package fr.francois.aoc2026.day2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FulminatingFarmland {
    private final Map<String, Long> wayPoints = Map.of(
            "r", 0L,
            "o", 1L,
            "y", 2L,
            "g", 3L,
            "b", 4L,
            "v", 5L
    );

    public long getDistance(String w1, String w2) {
        if (w1.equals(w2)) {
            return 6L;
        }
        return Math.floorMod(wayPoints.get(w2) - wayPoints.get(w1), 6L);
    }

    public long getProgramDistance(String program) {
        long totalDistance = 0;
        String[] wayPoints = ("r"+program).split("");
        for (int i = 0; i < wayPoints.length - 1; i++) {
            totalDistance += getDistance(wayPoints[i], wayPoints[i + 1]);
        }
        return totalDistance;
    }

    public String getRearrangedProgram(String program) {
        String[] programArray = program.split("");

        int index = 0;
        Set<String> uniqueWaypoints = new HashSet<>(Arrays.asList(programArray));
        String waypoint = "r";
        while (index < programArray.length) {
            uniqueWaypoints.remove(waypoint);
            final String currentWaypoint = waypoint;

            Arrays.sort(programArray, index, programArray.length, (s1, s2) -> currentWaypoint.equals(s1) ? -1 : currentWaypoint.equals(s2) ? 1 : Long.compare(getDistance(currentWaypoint, s1), getDistance(currentWaypoint, s2)));

            index = lastIndexOf(programArray, waypoint) + 1;
            if (index < programArray.length) {
                waypoint = farthest(uniqueWaypoints, currentWaypoint);
            }
        }

        return String.join("", programArray);
    }

    private String farthest(Set<String> uniqueWaypoints, String currentWaypoint) {
        String waypoint;
        waypoint = uniqueWaypoints.stream()
                .max((s1, s2) -> Long.compare(getDistance(currentWaypoint, s1), getDistance(currentWaypoint, s2)))
                .orElseThrow(() -> new IllegalStateException("No more waypoints available"));
        return waypoint;
    }

    private int lastIndexOf(String[] array, String value) {
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }
}
