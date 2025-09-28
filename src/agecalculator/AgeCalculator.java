package agecalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AgeCalculator extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField birthDateField;
    private JLabel ageLabel;

    public AgeCalculator() {
        // Create panel
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Birth date label and text field
        JLabel birthDateLabel = new JLabel("Enter Birth Date (yyyy-MM-dd):");
        birthDateField = new JTextField(10);
        panel.add(birthDateLabel);
        panel.add(birthDateField);

        // Button to calculate age
        JButton calculateButton = new JButton("Calculate Age");
        calculateButton.addActionListener(new CalculateAgeListener());
        panel.add(calculateButton);

        // Label to display age
        ageLabel = new JLabel("Age: ");
        panel.add(ageLabel);

        // Add panel to frame
        add(panel);

        // Set frame properties
        setSize(300, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private class CalculateAgeListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate birthDate = LocalDate.parse(birthDateField.getText(), formatter);
                LocalDate today = LocalDate.now();
                int age = today.getYear() - birthDate.getYear();
                if ((today.getMonthValue() < birthDate.getMonthValue()) ||
                        (today.getMonthValue() == birthDate.getMonthValue() && today.getDayOfMonth() < birthDate.getDayOfMonth())) {
                    age--;
                }
                ageLabel.setText("Age: " + age);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(null, "Invalid date format. Use yyyy-MM-dd.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AgeCalculator::new);
    }
}