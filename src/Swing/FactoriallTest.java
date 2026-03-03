package Swing;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FactoriallTest extends JFrame implements ActionListener {
    JLabel label1,label2;
    JTextField text1,text2;
    JButton button;
    FactoriallTest(){
        this.setLayout(null);
        this.setSize(400,400);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);


        label1=new JLabel("Enter num:");
        label1.setBounds(10,10,180,40);
        this.add(label1);

        text1=new JTextField();
        text1.setBounds(140,20,70,50);
        this.add(text1);

        button=new JButton("Factorial");
        button.setBounds(20,100,100,40);
        this.add(button);

        label2=new JLabel("Result : ");
        label2.setBounds(20,190,50,50);
        this.add(label2);

        text2=new JTextField();
        text2.setBounds(100,190,90,40);
        this.add(text2);

        button.addActionListener(this);


        this.setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        double num=Double.parseDouble(text1.getText());
        double fact=1;
        double i;
        if(e.getSource()==button){
            for(i=num;i>=1;i--){
                fact=fact*i;
            }
        }
        text2.setText(String.valueOf(fact));
    }
}
