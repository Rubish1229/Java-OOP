package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyFIrstApp extends JFrame implements ActionListener {
    public MyFIrstApp()
    {
        setLayout(null);

        JButton b =new JButton("Click");
        b.setBounds(380,250,100,60);
        add(b);
         setSize(800,700);
         setVisible(true);
         b.addActionListener(this); // regiseter the component
//
//        JTextField j=new JTextField();
//        j.setBounds(380,150,100,60);
//        add(j);
//        setSize(100,50);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        System.out.println("Oh my god! You have clicked...");
    }
}
