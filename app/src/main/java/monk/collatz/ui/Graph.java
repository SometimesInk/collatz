package monk.collatz.ui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import org.jspecify.annotations.NonNull;

/** A two dimensional graph element.
 * <p>
 * Bounds must be defined, as well a padding.
 * <p>
 * Data must remain within the first quadrant; this is not a graphing library.
 *
 * @since 1.0
 */
public class Graph extends JPanel {
  // Bounds
  private int pad;

  // Appearance
  private Color colorData = Color.RED;

  // Data
  @NonNull private final List<Integer> data = new ArrayList<>();
  private int maxData = Integer.MIN_VALUE;
  private int minData = Integer.MAX_VALUE;

  // Getters & setters
  public void setBounds(int x, int y, int w, int h, int pad) {
    super.setBounds(x, y, w, h);
    this.pad = Math.max(0, pad);
  }
  public void setData(List<Integer> points) {
    data.clear();
    minData = Integer.MAX_VALUE;
    maxData = Integer.MIN_VALUE;

    for (Integer point : points) {
      data.add(point);

      // Update extrema
      if (point > maxData) maxData = point;
      if (point < minData) minData = point;
    }
    repaint();
  }

  // Util methods
  private int getTop() { return getY(); }
  private int getBot() { return getY() + getHeight(); }
  private int getLeft() { return getX(); }
  private int getRight() { return getX() + getWidth(); }
  private int getTopPad() { return getTop() + pad; }
  private int getBotPad() { return getBot() - pad; }
  private int getLeftPad() { return getLeft() + pad; }
  private int getRightPad() { return getRight() - pad; }
  private int getWidthPad() { return getWidth() - (2 * pad); }
  private int getHeightPad() { return getHeight() - (2 * pad); }

  // Util methods for coordinate transformation
  private double getScaleX() { return data.size() <= 1 ? 1.0d : getWidthPad() / (data.size() - 1); }
  private double getScaleY() { int range = maxData - minData; return range == 0 ? 1.0d : getHeightPad() / (double) range; }
  private AffineTransform getTransform() {
    AffineTransform transform = new AffineTransform();
    transform.translate(getLeftPad(), getBotPad());
    transform.scale(getScaleX(), -getScaleY());
    transform.translate(0, -minData); return transform;
  }
  private Point2D coordTrans(AffineTransform transform, int index, int value) { return transform.transform(new Point2D.Double(Math.max(0, index), value), null); }
  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g.create();
    try {
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      // Draw data
      if (data.isEmpty()) return;
      AffineTransform transform = getTransform();
      g2.setColor(colorData);
      Point2D prev = coordTrans(transform, 0, data.get(0));
      for (int i = 1; i < data.size(); i++) {
        Point2D current = coordTrans(transform, i, data.get(i));
        g2.drawLine((int) prev.getX(), (int) prev.getY(), (int) current.getX(), (int) current.getY());
        prev = current;
      }
    } finally {
      g2.dispose();
    }
  }
}
