package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SquareTest extends JFrame implements ActionListener {
    JLabel label,resultLabel;
    JTextField text,resultText;
    JButton button;

    SquareTest()
    {
        this.setLayout(null);
        this.setSize(500,500);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        label=new JLabel("Enter num:");
        label.setBounds(30,80,100,60);
        this.add(label);

        text=new JTextField();
        text.setBounds(130,80,180,60);
        this.add(text);

        button =new JButton("Square");
        button.setBounds(30,160,90,40);
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createEtchedBorder());
        this.add(button);


        resultLabel=new JLabel("Result");
        resultLabel.setBounds(170,160,60,50);
        this.add(resultLabel);

        resultText=new JTextField();
        resultText.setBounds(240,164,70,40);
        this.add(resultText);


        button.addActionListener(this);
        this.setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        double total=0;
        double num=Double.parseDouble(text.getText());

        if(e.getSource()==button){
            total=num*num;
        }
        resultText.setText(String.valueOf(total));
    }
}
