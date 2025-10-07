public abstract class Shape {
    protected Point point;
    public static int count = 0;

    public Shape() {

    }
    public Shape(Point point) {
        this.point = point;
        count++;

    }

    public Point getPoint() {
        return point;
    }

    public void setPoint(Point point) {
        this.point = point;
    }

    public abstract double getPerimeter();
    public abstract double getArea();
    public abstract String toString();

}
