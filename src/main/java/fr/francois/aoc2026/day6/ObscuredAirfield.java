package fr.francois.aoc2026.day6;

import java.util.*;
import java.util.stream.Collectors;

public class ObscuredAirfield {

    public record Coordinate(int x, int y) {
        public static Coordinate of(String position) {
            String[] values = position.split(",");
            return new Coordinate(Integer.parseInt(values[0]), Integer.parseInt(values[1]));
        }

        public Set<Coordinate> neighborsAtDistance(int distance) {
            final Set<Coordinate> neighbors = new HashSet<>();
            for (int x = 0; x <= distance; x++) {
                neighbors.add(this.delta(x, distance-x));
                neighbors.add(this.delta(x, -(distance-x)));
                neighbors.add(this.delta(-x, distance-x));
                neighbors.add(this.delta(-x, -(distance-x)));
            }
            return neighbors;
        }

        public int manhattanDistance(Coordinate other) {
            return Math.abs(this.x - other.x) + Math.abs(this.y - other.y);
        }

        private Coordinate delta(int dx, int dy) {
            return new Coordinate(this.x + dx, this.y + dy);
        }

        @Override
        public String toString() {
            return String.join(",", Integer.toString(x), Integer.toString(y));
        }
    }

    private final Map<String, List<String>> graph = new HashMap<>();

    public ObscuredAirfield(String instructions) {
        for (String instruction : instructions.split("\n")) {
            String firstLight = instruction.substring(0, instruction.indexOf('-'));
            String[] lights = instruction.substring(instruction.indexOf('-') + 1).split(",");

            graph.computeIfAbsent(firstLight, k -> new ArrayList<>())
                    .addAll(List.of(lights));

            Arrays.stream(lights).forEach(light -> graph
                    .computeIfAbsent(light, k -> new ArrayList<>())
                    .add(firstLight));
        }
    }

    public String findCenter() {
        Set<String> notReachedLights = new HashSet<>(graph.keySet());

        Set<String> currentLights = findVertices();
        notReachedLights.removeAll(currentLights);
        while (notReachedLights.size() > 1) {
            currentLights = currentLights.stream()
                    .map(light -> graph.getOrDefault(light, List.of()))
                    .flatMap(Collection::stream)
                    .filter(notReachedLights::contains)
                    .collect(Collectors.toSet());
            notReachedLights.removeAll(currentLights);
        }
        if (notReachedLights.size() == 1) {
            return notReachedLights.stream().findFirst().orElseThrow();
        }
        else {
            throw new RuntimeException("Il ne reste plus d'element");
        }
    }

    private Set<String> findVertices() {
        return graph.keySet().stream()
                .filter(light -> graph.getOrDefault(light, List.of()).size() == 2)
                .collect(Collectors.toSet());
    }

    public String findCoordinates(String l1, String l2, String l3, String lightId) {
        Map<String, Coordinate> anchorCoordinates = Map.of(
                "1", Coordinate.of(l1),
                "2", Coordinate.of(l2),
                "3", Coordinate.of(l3));
        Map<String, Map<String, Integer>> anchorDistanceMaps = new HashMap<>();
        anchorCoordinates.keySet().forEach(anchor ->
                anchorDistanceMaps.put(anchor, computeDistanceMap(anchor)));

        Set<Coordinate> potentialCoordinates =
                findCoordinateCandidates(lightId, anchorCoordinates, anchorDistanceMaps);
        Map<String, Integer> targetDistances = computeDistanceMap(lightId);

        for (String light : graph.keySet()) {
            if (potentialCoordinates.size() <= 1) {
                break;
            }

            Set<Coordinate> candidates =
                    findCoordinateCandidates(light, anchorCoordinates, anchorDistanceMaps);
            if (candidates.size() == 1) {
                Coordinate knownCoordinate = candidates.iterator().next();
                int graphDistance = targetDistances.get(light);
                potentialCoordinates.removeIf(coordinate ->
                        coordinate.manhattanDistance(knownCoordinate) != graphDistance);
            }
        }

        if (potentialCoordinates.size() != 1) {
            throw new IllegalStateException(
                    "Expected one coordinate for light " + lightId + ", found " + potentialCoordinates);
        }
        return potentialCoordinates.iterator().next().toString();
    }

    private Set<Coordinate> findCoordinateCandidates(
            String lightId,
            Map<String, Coordinate> anchorCoordinates,
            Map<String, Map<String, Integer>> anchorDistanceMaps) {
        Set<Coordinate> candidates = null;
        for (String anchor : anchorCoordinates.keySet()) {
            int distance = anchorDistanceMaps.get(anchor).get(lightId);
            Set<Coordinate> atDistance =
                    anchorCoordinates.get(anchor).neighborsAtDistance(distance);
            if (candidates == null) {
                candidates = atDistance;
            } else {
                candidates.retainAll(atDistance);
            }
        }
        return candidates == null ? Set.of() : candidates;
    }

    private Map<String, Integer> computeDistanceMap(String lightId) {
        Map<String, Integer> distanceMap = new HashMap<>();

        Set<String> currentLights = new HashSet<>(List.of(lightId));
        distanceMap.put(lightId, 0);
        int distance = 0;
        while(!currentLights.isEmpty()) {
            distance++;
            final int currentDistance = distance;
            Set<String> nextLights = new HashSet<>();
            currentLights.stream()
                    .map(graph::get)
                    .flatMap(Collection::stream)
                    .filter(light -> !distanceMap.containsKey(light))
                    .forEach(light -> {
                        distanceMap.put(light, currentDistance);
                        nextLights.add(light);
                    });

            currentLights = nextLights;
        }

        return distanceMap;
    }
}
