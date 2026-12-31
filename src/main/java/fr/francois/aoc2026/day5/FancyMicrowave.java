package fr.francois.aoc2026.day5;

public class FancyMicrowave {
    private String display = "0";

    public FancyMicrowave() {}

    public FancyMicrowave(String display) {
        this.display = display;
    }

    public String getDisplay() {
        return display;
    }

    public void setDisplay(String display) {
        this.display = display;
    }

    public FancyMicrowave press(String button) {
        switch (button) {
            case String s when s.matches("\\[\\d+\\]") -> append(button);
            case String s when s.matches("\\[\\*\\d+\\]") -> multiply(button);
            case String s when s.matches("\\[\\/\\d+\\]") -> divide(button);
            case String s when s.matches("\\[\\d+->\\d+\\]") -> replace(button);
            case "[oct]" -> toOctal();
            case "[bksp]" -> deleteLastDigit();
            default -> throw new IllegalArgumentException("Unknown button: " + button);
        }
        return this;
    }

    private void deleteLastDigit() {
        if (display.length() == 1) {
            display = "0";
        }
        else {
            display = display.substring(0, display.length() - 1);
        }
    }

    private void toOctal() {
        display = Integer.toOctalString(Integer.parseInt(display));
    }

    private void replace(String button) {
        int oldValue = Integer.parseInt(button.substring(1, button.indexOf("->")));
        int newValue = Integer.parseInt(button.substring(button.indexOf("->") + 2, button.length() - 1));
        display = display.replaceAll(String.valueOf(oldValue), String.valueOf(newValue));
    }

    private void divide(String button) {
        int divisor = Integer.parseInt(button.substring(2, button.length() - 1));
        display = String.valueOf(Integer.parseInt(display) / divisor);
    }

    private void multiply(String button) {
        int multiplier = Integer.parseInt(button.substring(2, button.length() - 1));
        display = String.valueOf(Integer.parseInt(display) * multiplier);
    }

    private void append(String button) {
        if (display.equals("0")) {
            display = button.substring(1, button.length() - 1);
        } else {
            display += button.substring(1, button.length() - 1);
        }
    }
}
