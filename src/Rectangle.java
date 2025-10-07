public class Rectangle extends Shape {
    protected double width;
    protected double length;

    public Rectangle() {

    }

    /**
     * constructor.
     */
    public Rectangle(double width, double length, Point point) {
        super(point);
        this.width = width;
        this.length = length;
    }

    /**
     * constructor.
     */
    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (length + width);
    }

    @Override
    public String toString() {
        return "Rectangle["
                + "width=" + width
                + ",length=" + length
                + " x=" + point.getX()
                + "y=" + point.getY()
                + ']';
    }
}
