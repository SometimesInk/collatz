package monk.collatz.events;

import java.awt.event.*;
import javax.swing.*;

public class InputListener {
  private static final StringBuilder buffer = new StringBuilder();

  public static void setup(IBufferParser parser, JFrame frame) {
    JRootPane root = frame.getRootPane();
    InputMap im = root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
    ActionMap am = root.getActionMap();

    // Digits
    for (char c = '0'; c <= '9'; c++) {
      final char digit = c;
      im.put(KeyStroke.getKeyStroke(c), "digit_" + c);
      am.put("digit_" + c, new AbstractAction() {
        @Override public void actionPerformed(ActionEvent e) {
          buffer.append(digit);
        }
      });
    }

    // Minus
    im.put(KeyStroke.getKeyStroke('-'), "minus");
    am.put("minus", new AbstractAction() {
      @Override public void actionPerformed(ActionEvent e) {
        if (buffer.length() == 0) {
          buffer.append('-');
        }
      }
    });

    // Backspace
    im.put(KeyStroke.getKeyStroke("BACK_SPACE"), "backspace");
    am.put("backspace", new AbstractAction() {
      @Override public void actionPerformed(ActionEvent e) {
        if (buffer.length() > 0) {
          buffer.deleteCharAt(buffer.length() - 1);
        }
      }
    });

    // Enter
    im.put(KeyStroke.getKeyStroke("ENTER"), "enter");
    am.put("enter", new AbstractAction() {
      @Override public void actionPerformed(ActionEvent e) {
        if (buffer.length() == 0) return;
        parser.parse(buffer.toString());
        buffer.setLength(0);
      }
    });

    // Quit
    im.put(KeyStroke.getKeyStroke('q'), "quit");
    am.put("quit", new AbstractAction() {
      @Override public void actionPerformed(ActionEvent e) {
        System.exit(0);
      }
    });
  }
}
