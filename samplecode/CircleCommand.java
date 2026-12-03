import java.awt.Point;

public class CircleCommand extends Command {
  private final Circle circle;

  public CircleCommand(Point p1, Point p2) {
    Point center = new Point((int) Math.round((p1.getX() + p2.getX()) / 2),
                             (int) Math.round((p1.getY() + p2.getY()) / 2));
    int radius = (int) Math.round(p1.distance(p2) / 2);
    circle = new Circle(center, radius);
  }
  public void execute() { model.addItem(circle); }
  public boolean undo() { model.removeItem(circle); return true; }
  public boolean redo() { execute(); return true; }
}
