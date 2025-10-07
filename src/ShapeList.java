import java.util.ArrayList;
import java.util.List;

public class ShapeList {
    private List<Shape> shapes;
    public  ShapeList() {
        shapes = new ArrayList<>();
    }
    public void addShape(Shape shape) {
        shapes.add(shape);
    }
    public void getInfoShape() {
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
    }
    public void getInfoPoint() {
        for (Shape shape: shapes) {
            System.out.println("x=" +shape.getPoint().getX() + " "
                               + "y=" + shape.getPoint().getY());
        }
    }
}
