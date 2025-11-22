package java6_3.Model;

public class PetModel {
    private double x;
    private double y;

    public void move(double targetX, double targetY, double width, double height) {
        if (targetX - width > x) {
            x += 2;
        }
        if (targetX < x) {
            x -= 2;
        }
        if (targetY - height > y) {
            y += 2;
        }
        if (targetY < y) {
            y -= 2;
        }
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }

}