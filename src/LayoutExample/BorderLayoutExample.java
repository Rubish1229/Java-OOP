package LayoutExample;

import javax.swing.*;
import java.awt.*;

public class BorderLayoutExample extends JFrame{
    JButton button1,button2,button3,button4,button5;
    BorderLayoutExample(){
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        button1=new JButton("button1");
        button2=new JButton("button2");
        button3=new JButton("button3");
        button4=new JButton("button4");
        button5=new JButton("button5");

        this.add(button1,BorderLayout.NORTH);
        this.add(button2,BorderLayout.SOUTH);
        this.add(button3,BorderLayout.WEST);
        this.add(button4,BorderLayout.CENTER);
        this.add(button5,BorderLayout.EAST);

        setSize(400,400);
        setVisible(true);

    }
}
