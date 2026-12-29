package fr.francois.aoc2026.day3;

import java.util.function.BiPredicate;

public class FoggyForest {

    public record Position(int x, int y) {}

    public int countSquares(String input) {
        return countSquares(input, this::isTopRightSquare);
    }

    public int countRotatedSquares(String input) {
        return countSquares(input, this::isTopRightRotatedSquare);
    }

    private int countSquares(String input, BiPredicate<Position, Position> isTopRight) {
        int nbSquares = 0;
        String[] lines = input.split("\n");
        Position topLeft = new Position(-1, 0);

        while(topLeft != null) {
            topLeft = findNext(lines, topLeft, '#');
            if (topLeft != null) {
                nbSquares += countSquares(lines, topLeft, isTopRight);
            }
        }

        return nbSquares;
    }

    private Position findNext(String[] lines, Position current, char target) {
        int x = current.x;
        int y = current.y;
        while (y < lines.length) {
            String line = lines[y];
            if (y > current.y)
                x = -1;

            int index = line.indexOf(target, x+1);
            if (index != -1) {
                return new Position(index, y);
            }
            y++;
        }
        return null;
    }

    private int countSquares(String[] lines, Position topLeft, BiPredicate<Position, Position> isTopRight) {
        int nbSquares = 0;
        Position topRight = findNext(lines, topLeft, '#');
        while (topRight != null) {
            if (isTopRight.test(topLeft, topRight)) {
                Position bottomLeft = computeBottomLeft(topLeft, topRight);
                if (isInGrid(lines, bottomLeft) && lines[bottomLeft.y].charAt(bottomLeft.x) == '#') {
                    Position bottomRight = computeBottomRight(topLeft, topRight);
                    if (isInGrid(lines, bottomRight) && lines[bottomRight.y].charAt(bottomRight.x) == '#') {
                        nbSquares++;
                    }
                }
            }
            topRight = findNext(lines, topRight, '#');
        }

        return nbSquares;
    }

    private boolean isInGrid(String[] lines, Position position) {
        return position.x >= 0
                && position.y >= 0
                && position.y < lines.length
                && position.x < lines[position.y].length();
    }

    private Position computeBottomLeft(Position topLeft, Position topRight) {
        return new Position(topLeft.x - (topRight.y - topLeft.y),
                        topLeft.y + (topRight.x - topLeft.x));
    }

    private Position computeBottomRight(Position topLeft, Position topRight) {
        return new Position(topRight.x - (topRight.y - topLeft.y),
                topRight.y + (topRight.x - topLeft.x));
    }

    private boolean isTopRightRotatedSquare(Position topLeft, Position topRight) {
        return topRight.x > topLeft.x && topRight.y >= topLeft.y;
    }

    private boolean isTopRightSquare(Position topLeft, Position topRight) {
        return topRight.x > topLeft.x && topRight.y == topLeft.y;
    }
}
