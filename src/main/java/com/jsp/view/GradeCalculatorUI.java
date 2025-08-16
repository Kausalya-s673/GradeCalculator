package com.jsp.view;

import com.jsp.controller.GradeController;

import javax.swing.*;
import java.awt.*;

public class GradeCalculatorUI extends JFrame {
    private JTextField mathField = new JTextField(5);
    private JTextField scienceField = new JTextField(5);
    private JTextField englishField = new JTextField(5);
    private JLabel resultLabel = new JLabel("Grade: ");
    private JLabel messageLabel = new JLabel("Status: ");
    private GradeController controller = new GradeController();

    public GradeCalculatorUI() {
        setTitle("Grade Calculator");
        setSize(500, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Math:"));
        add(mathField);
        add(new JLabel("Science:"));
        add(scienceField);
        add(new JLabel("English:"));
        add(englishField);

        JButton calculateButton = new JButton("Calculate");
        calculateButton.addActionListener(e -> {
            try {
                int math = Integer.parseInt(mathField.getText());
                int science = Integer.parseInt(scienceField.getText());
                int english = Integer.parseInt(englishField.getText());
                String[] result = controller.processGrades(math, science, english);
                resultLabel.setText("Grade: " + result[0]);
                messageLabel.setText("Status: " + result[1]);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Grade: Invalid input!");
                messageLabel.setText("Status: Please enter valid marks.");
            }
        });

        add(calculateButton);
        add(resultLabel);
        add(messageLabel);
        setVisible(true);
    }
}
