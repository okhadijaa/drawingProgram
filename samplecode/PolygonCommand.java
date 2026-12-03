import java.awt.Point;

public class PolygonCommand extends Command {
  private final Polygon polygon;

  public PolygonCommand() {
    polygon = new Polygon();
  }

  public void addPoint(Point point) {
    polygon.addPoint(point);
    model.setChanged();
  }

  public void finish() {
    polygon.close();
    model.setChanged();
  }

  public void execute() {
    model.addItem(polygon);
  }

  public boolean undo() {
    model.removeItem(polygon);
    return true;
  }

  public boolean redo() {
    execute();
    return true;
  }

  // Also close the shape if another command ends this command.
  public boolean end() {
    finish();
    return true;
  }
}
