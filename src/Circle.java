public class Circle extends Shape {
    protected double radius;

    public Circle() {

    }
    /**
     * constructor.
     */
    public Circle(double radius) {
        this.radius = radius;
    }

    /**
     * constructor.
     */
    public Circle(double radius,Point point) {
        super(point);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    /**
     *tinh area.
     */
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    /**
     * tinh chu vi.
     */
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle["
                + "radius=" + radius
                + "x=" + point.getX()
                + "y=" + point.getY()
                + ']';
    }
}
