package com.example.calculator;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SimpleLayoutCalculator extends JFrame {
    private final JComboBox<String> themeBox =
        new JComboBox<>(new String[]{"Black on White", "Blue on Yellow"});
    private final JTextField tf1 = new JTextField("0", 5);
    private final JTextField tf2 = new JTextField("0", 5);
    private final JTextField tfResult = new JTextField("0", 8);
    private final JComboBox<String> opBox =
        new JComboBox<>(new String[]{"+", "-", "*", "/"});

    public SimpleLayoutCalculator() {
        super("Calculator");
        setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);

        // === Top row: Color Scheme label + combo ===
        g.gridx = 0; g.gridy = 0;
        add(new JLabel("Color Scheme"), g);
        g.gridx = 1; g.gridwidth = 4;
        add(themeBox, g);
        g.gridwidth = 1;

        // === Middle row: first number, up/down buttons, operator, second number ===
        // TextField 1
        g.gridx = 0; g.gridy = 1;
        add(tf1, g);

        // Up button for tf1
        JButton up1 = new JButton("↑");
        g.gridx = 1;
        add(up1, g);

        // Operator combo
        g.gridx = 2;
        add(opBox, g);

        // TextField 2
        g.gridx = 3;
        add(tf2, g);

        // Up button for tf2
        JButton up2 = new JButton("↑");
        g.gridx = 4;
        add(up2, g);

        // Down button row
        JButton down1 = new JButton("↓");
        g.gridx = 1; g.gridy = 2;
        add(down1, g);

        JButton down2 = new JButton("↓");
        g.gridx = 4; g.gridy = 2;
        add(down2, g);

        // === Bottom row: Result label + text field ===
        g.gridx = 0; g.gridy = 3;
        add(new JLabel("Result"), g);
        g.gridx = 1; g.gridwidth = 4;
        tfResult.setEditable(false);
        add(tfResult, g);

        // === Listeners ===
        ActionListener recalc = e -> calculate();
        tf1.addActionListener(recalc);
        tf2.addActionListener(recalc);
        opBox.addActionListener(recalc);
        themeBox.addActionListener(e -> applyTheme());

        // Step buttons
        up1.addActionListener(e -> step(tf1, 10));
        down1.addActionListener(e -> step(tf1, -10));
        up2.addActionListener(e -> step(tf2, 10));
        down2.addActionListener(e -> step(tf2, -10));

        // Initialize
        applyTheme();
        calculate();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void step(JTextField tf, int d) {
        try {
            int v = Integer.parseInt(tf.getText().trim());
            tf.setText(String.valueOf(v + d));
            calculate();
        } catch (NumberFormatException ex) {
            tf.setText("0");
        }
    }

    private void calculate() {
        try {
            double a = Double.parseDouble(tf1.getText().trim());
            double b = Double.parseDouble(tf2.getText().trim());
            String op = (String) opBox.getSelectedItem();
            double res = 0;
            switch (op) {
                case "+": res = a + b; break;
                case "-": res = a - b; break;
                case "*": res = a * b; break;
                case "/": res = (b != 0) ? a / b : Double.NaN; break;
            }
            tfResult.setText(String.valueOf(res));
        } catch (Exception e) {
            tfResult.setText("Err");
        }
    }

    private void applyTheme() {
        String choice = (String) themeBox.getSelectedItem();
        if ("Blue on Yellow".equals(choice)) {
            getContentPane().setBackground(Color.YELLOW);
            setComponentColors(Color.BLUE, Color.YELLOW);
        } else {
            getContentPane().setBackground(Color.WHITE);
            setComponentColors(Color.BLACK, Color.WHITE);
        }
    }

    private void setComponentColors(Color fg, Color bg) {
        for (Component c : getContentPane().getComponents()) {
            if (c instanceof JTextField) {
                c.setBackground(bg);
                c.setForeground(fg);
            } else if (c instanceof JLabel) {
                c.setForeground(fg);
            } else if (c instanceof JButton || c instanceof JComboBox) {
                c.setForeground(fg);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimpleLayoutCalculator::new);
    }
}
