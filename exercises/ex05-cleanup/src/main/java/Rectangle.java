/** Represents a rectangle with a width and height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param width the rectangle's width
   * @param height the rectangle's height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns this rectangle's area.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle's width and height.
   *
   * @param factor the scale factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Returns whether this rectangle has a larger area than {@code other}.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle's area is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
