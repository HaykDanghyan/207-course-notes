import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — handling button clicks.
 *
 * Each click increments the counter and updates the label to {@code "Count: N"}
 * through a button action listener.
 *
 * You can run {@code main} to see the window and click the button yourself, and
 * the tests click the button for you (with {@code button.doClick()}) and check
 * the label.
 *
 * Relevant reading: 4.3 Handling button clicks.
 */
public class CounterPanel extends JPanel {

  private int count = 0;
  private final JButton button = new JButton("Click me");
  private final JLabel label = new JLabel("Count: 0");

  /** Builds the panel and wires up the button. */
  public CounterPanel() {
    add(label);
    add(button);
    button.addActionListener(event -> {
      count++;
      label.setText("Count: " + count);
    });
  }

  /**
   * Returns the button, so tests (and you) can click it.
   *
   * @return the button
   */
  public JButton getButton() {
    return button;
  }

  /**
   * Returns the label that displays the count.
   *
   * @return the label
   */
  public JLabel getLabel() {
    return label;
  }

  /** Shows the panel in a window so you can click the button yourself. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Counter");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(new CounterPanel());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
