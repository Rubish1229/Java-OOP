package SelfSwing;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MyFrame extends JFrame implements KeyListener {

    JLabel label;
    ImageIcon icon;

    MyFrame(){
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(700,700);
        this.addKeyListener(this);
        this.setVisible(true);

        icon=new ImageIcon("D:\\Download\\download.png");

        label=new JLabel();
        label.setBounds(0,0,100,100);
        label.setIcon(icon);


        this.setVisible(true);
//        label.setForeground(Color.black);
//        label.setBackground(Color.blue);
//        label.setOpaque(true);
        this.add(label);
        this.getContentPane().setBackground(Color.black);

    }

    @Override
    public void keyTyped(KeyEvent e) {
    switch(e.getKeyChar()){
        case 'a':
            label.setLocation(label.getX()-10,label.getY());
            break;

        case 'w':
            label.setLocation(label.getX(),label.getY()-10);
            break;

        case 's':
            label.setLocation(label.getX(), label.getY()+10);
            break;

        case 'd':
            label.setLocation(label.getX()+10, label.getY());
            break;
    }
    }

    @Override
    public void keyPressed(KeyEvent e) {
    switch (e.getKeyCode()){
        case 37:
            label.setLocation(label.getX()-10,label.getY());
            break;

        case 38:
            label.setLocation(label.getX(), label.getY()-10);
            break;

        case 39:
            label.setLocation(label.getX()+10,label.getY());
            break;

        case 40:
            label.setLocation(label.getX(),label.getY()+10);
            break;
    }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("You have released key char : "+e.getKeyChar());
        System.out.println("You have released key code : "+e.getKeyCode());
    }
}
