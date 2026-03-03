package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class MYSecondApp extends JFrame implements ActionListener {
    JTextField textField;
    JButton button;
    JLabel label;
    public MYSecondApp(){

        getContentPane().setBackground(Color.gray);

        setLayout(null);
        textField=new JTextField();
        textField.setBounds(320,200,200,100);
        add(textField);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        button =new JButton("Enter");
        button.setBounds(360,350,100,40);
        add(button);
        button.addActionListener(this);

        label=new JLabel();
        label.setBounds(350,400,300,60);
        add(label);

        setSize(800,800);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        String name=textField.getText();

        label.setText("Welcome "+ name);
    }
}
