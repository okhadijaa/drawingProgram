import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PolygonButton extends JButton
    implements ActionListener {

  private final UndoManager undoManager;
  private final View view;
  private final JPanel drawingPanel;

  public PolygonButton(UndoManager undoManager,
                       View view, JPanel drawingPanel) {
    super("Polygon");

    this.undoManager = undoManager;
    this.view = view;
    this.drawingPanel = drawingPanel;

    addActionListener(this);
  }

  public void actionPerformed(ActionEvent event) {
    view.setCursor(
        Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));

    drawingPanel.addMouseListener(new MouseHandler());
  }

  private class MouseHandler extends MouseAdapter {
    private PolygonCommand polygonCommand;

    public void mouseClicked(MouseEvent event) {
      if (SwingUtilities.isLeftMouseButton(event)) {
        Point point = View.mapPoint(event.getPoint());

        if (polygonCommand == null) {
          polygonCommand = new PolygonCommand();
          polygonCommand.addPoint(point);
          undoManager.beginCommand(polygonCommand);
        } else {
          polygonCommand.addPoint(point);
        }

      } else if (SwingUtilities.isRightMouseButton(event)) {
        if (polygonCommand != null) {
          polygonCommand.finish();
          undoManager.endCommand(polygonCommand);
          polygonCommand = null;
        }

        drawingPanel.removeMouseListener(this);
        view.setCursor(Cursor.getDefaultCursor());
      }
    }
  }
}
