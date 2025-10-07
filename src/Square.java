public class Square extends Rectangle {
    public Square() {

    }

    /**
     * constructor.
     */
    public Square(double side) {
        super(side, side);
    }

    /**
     * constructor.
     */
    public Square(double side,Point point) {
        super(side, side, point);
    }

    /**
     *
     */
    public double getSide() {
        return this.getWidth();
    }

    /**
     * setSide.
     */
    public void setSide(double side) {
        super.setLength(side);
        super.setWidth(side);
    }

    @Override
    public void setWidth(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public void setLength(double side) {
        super.setLength(side);
        super.setWidth(side);
    }

    @Override
    public String toString() {
      return  "Square["
               + "side=" + this.width
               + " x=" + point.getX()
               + "y=" + point.getY()
               + ']';
    }
}
