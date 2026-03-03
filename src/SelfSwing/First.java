package SelfSwing;
import javax.swing.*;
import java.awt.*;

public class First {
    public static void main(String[] args) {
        JFrame frame=new JFrame(); //crates a frame
        frame.setTitle("First GUI practise!"); //sets title of a frame
        frame.setSize(800,700); // sets x and y dimesnion of frame
        frame.setVisible(true); //makes frame visible
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exit out of application
        frame.setResizable(false);

        ImageIcon image=new ImageIcon("C:\\Users\\DeLL\\IdeaProjects\\OOP_in_Java\\src\\SelfSwing\\logo.png");
        frame.setIconImage(image.getImage());
        frame.getContentPane().setBackground(new Color(220,130,70));
    }

}
