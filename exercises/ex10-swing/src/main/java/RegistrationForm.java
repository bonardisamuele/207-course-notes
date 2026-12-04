import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window and compare it with the target
 * screenshot in the notes. The form stacks two labelled text fields above
 * a centred row containing the Submit and Cancel buttons.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel with a separate row for each field and one for the buttons.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

    JPanel firstName = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
    firstName.add(new JLabel("First name:"));
    firstName.add(new JTextField(12));

    JPanel lastName = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
    lastName.add(new JLabel("Last name:"));
    lastName.add(new JTextField(12));

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    panel.add(firstName);
    panel.add(lastName);
    panel.add(buttons);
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
