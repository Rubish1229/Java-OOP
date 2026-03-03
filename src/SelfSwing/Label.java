package SelfSwing;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Label {
    public static void main(String[] args) {

     ImageIcon image=new ImageIcon("D:\\Download\\solar.gif");
     Border border=BorderFactory.createLineBorder(Color.white,10);
    JLabel label=new JLabel();
    label.setText("Welcom to GUI ");
    label.setIcon(image);
    label.setHorizontalTextPosition(JLabel.CENTER);
    label.setVerticalTextPosition(JLabel.TOP);
    label.setForeground(new Color(255,255,255));
    label.setBackground(Color.black);
    label.setOpaque(true);
    label.setBorder(border);
    label.setHorizontalAlignment(JLabel.CENTER);
    label.setVerticalAlignment(JLabel.CENTER);
        JFrame frame=new JFrame();
        frame.setTitle("Space-Exploration");
        frame.setSize(900,800);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(label);

        ImageIcon icon=new ImageIcon("D:\\Download\\COSMIC EYE\uD83C\uDF0C\uD83D\uDC40 #space #art #nasa #cosmos #aiart.jpeg");
        frame.setIconImage(icon.getImage());

}
}
