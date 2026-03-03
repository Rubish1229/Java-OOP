package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseListenerExample extends JFrame implements MouseListener {
    JLabel label1,label2;
    MouseListenerExample(){
        label1=new JLabel();
        label1.setBounds(20,50,200,400);
        add(label1);

        label2=new JLabel();
        label2.setBounds(20,100,200,20);
        add(label2);

        addMouseListener(this);
        this.setLayout(null);
        this.setSize(500,500);
        this.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {

        label1.setText("Mouse clicked : "+"x : "+e.getX()+", y:"+e.getY());
        Graphics g=getGraphics();
            g.setColor(Color.red);
            g.fillOval(e.getX(),e.getY(),10,10);

        }


    @Override
    public void mousePressed(MouseEvent e) {
        label2.setText("Mouse pressed");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        label2.setText("Mouse released");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    label1.setText("Mouse entered");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        label1.setText("Mouse exited");

    }
}
