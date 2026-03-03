package LayoutExample;

import javax.swing.*;
import java.awt.*;

public class FlowLayoutExample extends JFrame{
    JButton button1,button2;
    JTextField text1,text2;
    FlowLayoutExample(){
        setLayout(new FlowLayout(FlowLayout.LEADING));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        button1=new JButton("Click");
        add(button1);
        button2=new JButton("Submit");
        add(button2);

        text1=new JTextField();
        text1.setPreferredSize(new Dimension(120,50));
        add(text1);
        text2=new JTextField();
        text2.setPreferredSize(new Dimension(120,50));
        add(text2);


        setSize(900,600);
        setVisible(true);
    }
}
