import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CircleButton extends JButton implements ActionListener {
  private final UndoManager undoManager;
  private final View view;
  private final JPanel drawingPanel;
  private Point firstPoint;
  private final MouseAdapter mouseHandler = new MouseAdapter() {
    public void mouseClicked(MouseEvent event) {
      if (!SwingUtilities.isLeftMouseButton(event)) return;
      Point point = View.mapPoint(event.getPoint());
      if (firstPoint == null) {
        firstPoint = point;
      } else {
        CircleCommand command = new CircleCommand(firstPoint, point);
        undoManager.beginCommand(command);
        undoManager.endCommand(command);
        firstPoint = null;
        drawingPanel.removeMouseListener(this);
        view.setCursor(Cursor.getDefaultCursor());
      }
    }
  };
  public CircleButton(UndoManager undoManager, View view, JPanel drawingPanel) {
    super("Circle");
    this.undoManager = undoManager;
    this.view = view;
    this.drawingPanel = drawingPanel;
    addActionListener(this);
  }
  public void actionPerformed(ActionEvent event) {
    firstPoint = null;
    view.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
    drawingPanel.addMouseListener(mouseHandler);
  }
}
