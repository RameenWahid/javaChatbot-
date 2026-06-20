/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.salon.assignmenttask;

/**
 *
 * @author Rameen Wahid
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class AIChatbot extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private Map<String, String> faqResponses;

    public AIChatbot() {
        // Initialize FAQ responses (Tailored for Salon / E-Commerce System)
        faqResponses = new HashMap<>();
        faqResponses.put("hello", "Hello! Welcome to our Smart Assistant. How can I help you today?");
        faqResponses.put("hi", "Hi there! What can I do for you?");
        faqResponses.put("help", "I can assist you with services, booking information, prices, and tracking.");
        faqResponses.put("hours", "We are open from 9:00 AM to 9:00 PM, Monday through Saturday.");
        faqResponses.put("services", "We offer hair styling, facials, manicures, and premium beauty products!");
        faqResponses.put("price", "Our service prices range from $20 to $150. Would you like a specific price list?");
        faqResponses.put("order", "You can track your order or check service bookings by providing your ID.");
        faqResponses.put("bye", "Goodbye! Thank you for chatting with us. Have a stunning day!");
        
        // Setup GUI Layout & Title
        setTitle("AI Smart Assistant");
        setSize(420, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Color Theme Styling Configurations
        Color backgroundColor = new Color(33, 33, 33);     // Deep matte dark gray
        Color fieldColor = new Color(48, 48, 48);          // Slightly lighter gray for fields
        Color textColor = new Color(245, 245, 245);        // Clear white text
        Color accentColor = new Color(186, 104, 200);      // Soft Purple Accent for button
        Font customFont = new Font("Segoe UI", Font.PLAIN, 14);

        // Chat History Area Styling
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(customFont);
        chatArea.setBackground(backgroundColor);
        chatArea.setForeground(textColor);
        chatArea.setMargin(new Insets(10, 10, 10, 10)); // Internal spacing
        
        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // Seamless borderless panel
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Input Control Panel
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 0));
        bottomPanel.setBackground(backgroundColor);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        inputField = new JTextField();
        inputField.setFont(customFont);
        inputField.setBackground(fieldColor);
        inputField.setForeground(textColor);
        inputField.setCaretColor(textColor); // Blinking cursor matches text
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(fieldColor, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8))); // Internal text padding

        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setBackground(accentColor);
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // Welcome Message
        chatArea.append("Bot: Hello! I am your virtual assistant. How can I guide you today?\n");

        // Unified Message Dispatch Action
        ActionListener sendAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userText = inputField.getText().trim();
                if (!userText.isEmpty()) {
                    chatArea.append("You: " + userText + "\n");
                    inputField.setText("");
                    getBotResponse(userText);
                }
            }
        };

        sendButton.addActionListener(sendAction);
        inputField.addActionListener(sendAction);
    }

    // Simple Keyword NLP Mapping Logic
    private void getBotResponse(String userText) {
        String message = userText.toLowerCase();
        String response = "I'm sorry, I couldn't find a direct answer for that. Try asking about our 'services', 'hours', or 'prices'!";

        for (String key : faqResponses.keySet()) {
            if (message.contains(key)) {
                response = faqResponses.get(key);
                break;
            }
        }
        
        chatArea.append("Bot: " + response + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AIChatbot().setVisible(true);
        });
    }
}