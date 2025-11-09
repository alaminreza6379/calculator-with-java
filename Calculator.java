import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;


public class Calculator{
    int boardWidth = 360;
    int boardHeight = 540;

    Color customLightGray = new Color(161, 175, 180);
    Color customBlue = new Color(107, 184, 213);
    Color customDarkGray = new Color(86, 90, 91);
    Color customBlack = new Color(28, 28, 28);

    String[] buttonValues = {
        "AC", "+/-", "%", "\u00F7", // ÷
        "7", "8", "9", "\u00D7",    // ×
        "4", "5", "6", "-", 
        "1", "2", "3", "+", 
        "0", ".", "\u221A", "="      // √
    };

    String[] rightSymbols = {"\u00F7", "\u00D7", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String a = "0";
    String op = null;
    String b = null;

    Calculator(){
        //frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 60));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5,4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for (int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            button.setFocusable(false);
            buttonsPanel.add(button);
            button.setBorder(new LineBorder(customBlack));

            
            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customBlue);
                button.setForeground(Color.WHITE);
            }
            else {
                button.setBackground(customDarkGray);
                button.setForeground(Color.WHITE);
            }
            buttonsPanel.add(button);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();

                    if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                        if (buttonValue == "=") {
                            if (a != null) {
                                b = displayLabel.getText();
                                double numa = Double.parseDouble(a);
                                double numb = Double.parseDouble(b);   

                                if (op == "+") {
                                    displayLabel.setText(removeZeroDecimal(numa + numb));
                                }
                                else if (op == "-") {
                                    displayLabel.setText(removeZeroDecimal(numa - numb));
                                }
                                else if (op == "\u00D7") {
                                    displayLabel.setText(removeZeroDecimal(numa * numb));
                                }
                                else if (op == "\u00F7") {
                                    displayLabel.setText(removeZeroDecimal(numa / numb));
                                }
                                clearAll();
                            }
                        }
                        else if ("+-\u00D7\u00F7".contains(buttonValue)) {
                            if (op == null) {
                                a = displayLabel.getText();
                                displayLabel.setText("0");
                                b = "0";
                            }
                            op = buttonValue;
                            
                        }
                    }

                    else if (Arrays.asList(topSymbols).contains(buttonValue)) {
                        if (buttonValue == "AC") {
                            clearAll();
                            displayLabel.setText("0");    
                        }
                        else if (buttonValue == "+/-") {
                            double dispNum = Double.parseDouble(displayLabel.getText());
                            dispNum = dispNum * -1;
                            displayLabel.setText(removeZeroDecimal(dispNum));
                        }
                        else if (buttonValue == "%") {
                            double dispNum = Double.parseDouble(displayLabel.getText()) / 100;
                    		displayLabel.setText(removeZeroDecimal(dispNum));
                        }
                    }

                    else {
                        if (buttonValue == ".") {
                            if (!displayLabel.getText().contains(buttonValue)) {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }
                        else if (buttonValue == "\u221A") {
                            double dispNum = Double.parseDouble(displayLabel.getText());
                            dispNum = Math.sqrt(dispNum);
                            displayLabel.setText(removeZeroDecimal(dispNum));
                        }
                        else if("0123456789".contains(buttonValue)) {
                            if (displayLabel.getText() == "0") 
                                displayLabel.setText(buttonValue);
                            else 
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                        }
                    }
                }
            }
            );
            frame.setVisible(true);
        }

    }

    void clearAll() {
        a = "0";
        b = null;
        op = null;
    }

    String removeZeroDecimal(double dispNum) {
        if (dispNum % 1 == 0) {
            return Integer.toString((int) dispNum);
        }
        return Double.toString(dispNum);
    }


    public static void main(String[] args) {
        new Calculator();
    }

}