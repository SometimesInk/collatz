package monk.collatz.ui;

import java.awt.Dimension;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;
import javax.swing.*;
import monk.collatz.events.IBufferParser;
import monk.collatz.events.InputListener;
import monk.collatz.math.CollatzCalculator;

public class Window implements IBufferParser {
  private JFrame frame = new JFrame();
  private Graph graph = new Graph();

  public Window(int w, int h, int pad, List < Integer > initialValues) {
    System.out.println("Creating window.");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(w, h);
    frame.setLayout(null);
    frame.setLocationRelativeTo(null);

    // Resize
    frame.addComponentListener(new ComponentAdapter() {
      @Override public void componentResized(ComponentEvent e) {
        Dimension newSize = ((JFrame) e.getSource()).getSize();
        graph.setBounds(0, 0, newSize.width, newSize.height, pad);
      }
    });

    // Setup input
    InputListener.setup(this, frame);

    // Define graph
    graph.setBounds(0, 0, w, h, pad);
    graph.setData(initialValues);
    frame.add(graph);
    frame.setVisible(true);
  }

  @Override public void parse(String buffer) {
    System.out.println("Parsing buffer '" + buffer + "'");
    int seed = Integer.valueOf(buffer);
    List <Integer> values = CollatzCalculator.getValues(seed);

    graph.setData(values);
  }
}
