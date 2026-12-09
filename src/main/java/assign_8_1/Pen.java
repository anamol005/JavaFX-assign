package assign_8_1;

public class Pen {

    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");

        private final String color;

        Color(String color) {
            this.color = color;
        }

        @Override
        public String toString() {
            return color;
        }
    }

    private Color color;
    private boolean capOn;

    public Pen() {
        color = Color.RED;
        capOn = true;
    }

    public Pen(Color color) {
        this.color = color;
        capOn = true;
    }

    public void capOff() {
        capOn = false;
    }

    public void capOn() {
        capOn = true;
    }

    public void changeColor(Color color) {
        this.color = color;
    }

    public String draw() {
        if (capOn) {
            return "";
        }

        return "Drawing " + color;
    }
}
