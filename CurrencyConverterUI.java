import javax.swing.*;
import java.awt.event.*;

public class CurrencyConverterUI {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Currency Converter");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JLabel label = new JLabel("Enter USD:");
        label.setBounds(50, 50, 100, 30);
        frame.add(label);

        JTextField textField = new JTextField();
        textField.setBounds(150, 50, 150, 30);
        frame.add(textField);

        String[] currencies = {"EUR", "GBP", "INR", "JPY"};
        JComboBox<String> comboBox = new JComboBox<>(currencies);
        comboBox.setBounds(150, 100, 150, 30);
        frame.add(comboBox);

        JButton button = new JButton("Convert");
        button.setBounds(150, 150, 100, 30);
        frame.add(button);

        JLabel result = new JLabel("");
        result.setBounds(150, 200, 200, 30);
        frame.add(result);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double usd = Double.parseDouble(textField.getText());
                double rate = 0;

                switch (comboBox.getSelectedItem().toString()) {
                    case "EUR": rate = 0.92; break;
                    case "GBP": rate = 0.79; break;
                    case "INR": rate = 82.50; break;
                    case "JPY": rate = 138.00; break;
                }

                double converted = usd * rate;
                result.setText("Result: " + converted);
            }
        });

        frame.setVisible(true);
    }
}