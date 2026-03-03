package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyListenerExample extends JFrame implements KeyListener {
    JLabel label;
    JTextArea area;
    KeyListenerExample(){
        label=new JLabel();
        label.setBounds(20,50,200,20);
        this.add(label);
        area = new JTextArea();
        area.setBounds(20,80,250,300);
        this.add(area);

        area.addKeyListener(this);

        this.setSize(400,400);
        this.setLayout(null);
        this.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        String text=area.getText();
        String words[]=text.split("\\s");
        label.setText("Words "+words.length+" | characters "+text.length());

    }
}
