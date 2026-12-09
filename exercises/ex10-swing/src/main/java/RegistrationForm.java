import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * The two labelled fields stack vertically and the buttons sit in a centred row
 * beneath them.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel with aligned label and input columns.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JTextField firstName = new JTextField(12);
    JTextField lastName = new JTextField(12);
    JLabel firstNameLabel = new JLabel("First name:");
    JLabel lastNameLabel = new JLabel("Last name:");
    firstNameLabel.setLabelFor(firstName);
    lastNameLabel.setLabelFor(lastName);

    JPanel labels = new JPanel(new GridLayout(2, 1, 0, 6));
    labels.add(firstNameLabel);
    labels.add(lastNameLabel);
    JPanel fields = new JPanel(new GridLayout(2, 1, 0, 6));
    fields.add(firstName);
    fields.add(lastName);

    JPanel names = new JPanel(new BorderLayout(8, 0));
    names.add(labels, BorderLayout.LINE_START);
    names.add(fields, BorderLayout.CENTER);

    JPanel buttons = new JPanel(new FlowLayout());
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    JPanel panel = new JPanel(new BorderLayout(0, 4));
    panel.setBorder(BorderFactory.createEmptyBorder(14, 20, 10, 20));
    panel.add(names, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.PAGE_END);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
