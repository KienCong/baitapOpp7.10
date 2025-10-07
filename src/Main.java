//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Circle circle = new Circle(10, new Point(1,1));
       Rectangle rectangle = new Rectangle(5, 6, new Point(5, 5));
       Square square = new Square(10,new Point(4, 4));
       ShapeList shapeList = new ShapeList();
       shapeList.addShape(circle);
       shapeList.addShape(rectangle);
       shapeList.addShape(square);
       System.out.println(Shape.count);
       shapeList.getInfoShape();
       shapeList.getInfoPoint();
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    }
}