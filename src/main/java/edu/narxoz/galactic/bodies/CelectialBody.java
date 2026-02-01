package edu.narxoz.galactic.bodies;

public abstract class CelectialBody {
    // private fields
    private String name;
    private double x;
    private double y;

    // constructor
    protected CelectialBody(String name, double x, double y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    // getters
    public String getName() { return name; }
    public double getX() { return x; }
    public double getY() { return y; }

    // distance calculation
    public double distanceTo(CelectialBody other) {
        if (other == null) throw new IllegalArgumentException("Other cannot be null");
        return Math.sqrt(Math.pow(other.x - x, 2) + Math.pow(other.y - y, 2));
    }

}
