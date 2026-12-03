import java.awt.Point;

public class Circle extends Item {
  private final Point center;
  private final int radius;

  public Circle(Point center, int radius) {
    this.center = new Point(center);
    this.radius = radius;
  }
  public boolean includes(Point point) {
    return Math.abs(distance(point, center) - radius) < 10.0;
  }
  public void render(UIContext uiContext) {
    uiContext.drawCircle(center, radius);
  }
}
