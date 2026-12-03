import java.awt.Point;
import java.awt.geom.Line2D;
import java.util.ArrayList;

public class Polygon extends Item {
  private final ArrayList<Point> points =
      new ArrayList<Point>();
  private boolean closed;

  public Polygon() {
    closed = false;
  }

  public void addPoint(Point point) {
    if (!closed) {
      points.add(new Point(point));
    }
  }

  public void close() {
    closed = true;
  }

  public void render(UIContext uiContext) {
    if (points.size() == 1) {
      uiContext.drawLine(points.get(0), points.get(0));
    }

    for (int i = 1; i < points.size(); i++) {
      uiContext.drawLine(points.get(i - 1), points.get(i));
    }

    if (closed && points.size() > 1) {
      uiContext.drawLine(
          points.get(points.size() - 1), points.get(0));
    }
  }

  public boolean includes(Point point) {
    if (points.size() == 1) {
      return distance(point, points.get(0)) < 10.0;
    }

    for (int i = 1; i < points.size(); i++) {
      if (Line2D.ptSegDist(
          points.get(i - 1).x, points.get(i - 1).y,
          points.get(i).x, points.get(i).y,
          point.x, point.y) < 10.0) {
        return true;
      }
    }

    if (closed && points.size() > 1) {
      Point last = points.get(points.size() - 1);
      Point first = points.get(0);

      return Line2D.ptSegDist(
          last.x, last.y, first.x, first.y,
          point.x, point.y) < 10.0;
    }

    return false;
  }
}
