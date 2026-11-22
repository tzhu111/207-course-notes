/** Represents a rectangle with width and height dimensions. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the specified width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of the rectangle.
   *
   * @return the width multiplied by the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the multiplier applied to width and height
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle has a strictly greater area than another rectangle.
   *
   * @param other the rectangle to compare against
   * @return {@code true} if this rectangle's area is larger, {@code false} otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
