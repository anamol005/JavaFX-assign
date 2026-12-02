package assign_6_3.model;

public class Pet {
    private double x = 200;
    private double y = 200;

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void move(double targetX, double targetY) {
        double dx = targetX - x;
        double dy = targetY - y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > 2) {
            x += dx / distance * 2;
            y += dy / distance * 2;
        } else {
            x = targetX;
            y = targetY;
        }
    }
}
