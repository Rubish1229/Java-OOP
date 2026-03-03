package SelfSwing;

import javax.swing.*;
import java.awt.*;

public class Panel extends JFrame {
    JPanel redPanel;
    JPanel bluePanel;
    JPanel greenPanel;


    JLabel label;

    Panel(){
        this.setLayout(null);
        this.setSize(800,800);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        ImageIcon icon1=new ImageIcon("D:\\Download\\download.png" );

        label=new JLabel();
        label.setText("Hi");
        label.setIcon(icon1);
        label.setVerticalAlignment(JLabel.BOTTOM);
        label.setHorizontalAlignment(JLabel.CENTER);

        redPanel=new JPanel();
        redPanel.setBounds(0,0,200,200);
        redPanel.setBackground(Color.red);
        add(redPanel);
        redPanel.add(label);




        bluePanel=new JPanel();
        bluePanel.setBounds(200,0,200,200);
        bluePanel.setBackground(Color.blue);
        add(bluePanel);

        greenPanel=new JPanel();
        greenPanel.setBounds(0,200,400,250);
        greenPanel.setBackground(Color.green);
        add(greenPanel);







        this.setVisible(true);
    }
}
