package fr.francois.aoc2026.day5;

import java.util.*;

public class RhythmicFactory {
    public record State(String display, int buttonIndex) {}

    public long getSumOfAllReachableNumbers(String buttons, int maxButtonPresses) {
        String[] availableButtons = buttons.split(" ");

        Set<Long> numbers = new HashSet<>();
        State[] states = new State[maxButtonPresses];
        int nbPresses = 0;
        states[0] = new State("0", -1);
        numbers.add(0L);

        while (nbPresses >= 0 && nbPresses < maxButtonPresses) {
            State previousState = states[nbPresses];
            if (previousState.buttonIndex == availableButtons.length - 1) {
                nbPresses --;
            }
            else {
                int buttonIndex = previousState.buttonIndex + 1;
                states[nbPresses] = new State(previousState.display, buttonIndex);

                FancyMicrowave fancyMicrowave = new FancyMicrowave(previousState.display);
                fancyMicrowave.press(availableButtons[buttonIndex]);
                if (fancyMicrowave.getDisplay().length() > 4)
                    continue;

                numbers.add(Long.parseLong(fancyMicrowave.getDisplay()));

                if (nbPresses < maxButtonPresses - 1) {
                    nbPresses ++;
                    states[nbPresses] = new State(fancyMicrowave.getDisplay(), -1);
                }
            }
        }

        return numbers.stream().mapToLong(Long::longValue).sum();
    }

    public long sumOfAllReachableNumbers(String buttons) {
        String[] availableButtons = buttons.split(" ");

        Set<Long> displaysHistory = new HashSet<>();
        Queue<Long> displaysToTest = new ArrayDeque<>();
        displaysHistory.add(0L);
        displaysToTest.add(0L);

        while(!displaysToTest.isEmpty()) {
            String display = displaysToTest.poll().toString();
            Arrays.stream(availableButtons)
                    .map(button -> new FancyMicrowave(display).press(button).getDisplay())
                    .filter(newDisplay -> newDisplay.length() <= 4)
                    .mapToLong(Long::parseLong)
                    .filter(displayValue -> !displaysHistory.contains(displayValue))
                    .forEach(displayValue -> {
                        displaysHistory.add(displayValue);
                        displaysToTest.add(displayValue);
                    });
        }

        return displaysHistory.stream().mapToLong(Long::longValue).sum();
    }
}
