/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trafficlight;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TrafficLight extends JFrame {
    private JRadioButton redButton, yellowButton, greenButton;
    private JPanel lightPanel;

    public TrafficLight() {
        setTitle("Traffic Light Simulation");
        setSize(200, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel for lights
        lightPanel = new JPanel() {
            Color lightColor = null;
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.RED);
                g.fillOval(50, 20, 50, 50);
                g.setColor(Color.YELLOW);
                g.fillOval(50, 90, 50, 50);
                g.setColor(Color.GREEN);
                g.fillOval(50, 160, 50, 50);

                if (lightColor != null) {
                    g.setColor(lightColor);
                    if (lightColor == Color.RED)
                        g.fillOval(50, 20, 50, 50);
                    else if (lightColor == Color.YELLOW)
                        g.fillOval(50, 90, 50, 50);
                    else
                        g.fillOval(50, 160, 50, 50);
                }
            }
            public void setLightColor(Color c) {
                lightColor = c;
                repaint();
            }
        };
        add(lightPanel, BorderLayout.CENTER);

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        ButtonGroup group = new ButtonGroup();
        redButton = new JRadioButton("Red");
        yellowButton = new JRadioButton("Yellow");
        greenButton = new JRadioButton("Green");

        group.add(redButton);
        group.add(yellowButton);
        group.add(greenButton);

        buttonPanel.add(redButton);
        buttonPanel.add(yellowButton);
        buttonPanel.add(greenButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Action listeners
        redButton.addActionListener(e -> lightPanel.setLightColor(Color.RED));
        yellowButton.addActionListener(e -> lightPanel.setLightColor(Color.YELLOW));
        greenButton.addActionListener(e -> lightPanel.setLightColor(Color.GREEN));

        setVisible(true);
    }

    public static void main(String[] args) {
        new TrafficLight();
    }
}
