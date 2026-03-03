package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.Border;

public class Calculator extends JFrame implements ActionListener {
    JTextField text,text1,text2;
    JLabel label,label1,label2,labelTitle;
    JButton buttonAdd,buttonSub,buttonMlt,buttonDiv;
    Font f1,f2;

    public Calculator(){
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(700,700);

        labelTitle=new JLabel("CALCULATOR");
        labelTitle.setBounds(250,40,90,70);
        this.add(labelTitle);

    f1=new Font("Arial",Font.BOLD,13);
    f2=new Font("Arial",Font.ITALIC,12);

        label1=new JLabel("First num");
        label1.setBounds(100,100,80,50);
        label1.setFont(f1);
        this.add(label1);
        text1 =new JTextField();
        text1.setBounds(200,100,180,50);
        text1.setForeground(Color.BLACK);
        text1.setBackground(Color.lightGray);
        add(text1);

        label2=new JLabel("Second num");
        label2.setBounds(100,160,80,50);
        label2.setFont(f1);
        this.add(label2);
        text2=new JTextField();
        text2.setBounds(200,170,180,50);
        text2.setForeground(Color.BLACK);
        text2.setBackground(Color.lightGray);
        add(text2);

        label=new JLabel("Result ");
        label.setBounds(100,230,100,50);
        label.setFont(f2);
        this.add(label);
        text=new JTextField("0");
        text.setBounds(200,230,180,50);
        text.setFont(f2);
        text.setForeground(Color.green);
        this.add(text);

        buttonAdd=new JButton("+");
        buttonAdd.setBounds(180,290,50,40);
        buttonAdd.setBackground(new Color(0xFF9500));
        buttonAdd.setForeground(Color.black);
        add(buttonAdd);

        buttonSub=new JButton("-");
        buttonSub.setBounds(240,290,50,40);
        buttonSub.setBackground(new Color(0xFF9500));
        buttonSub.setForeground(Color.black);
        add(buttonSub);

        buttonMlt=new JButton("*");
        buttonMlt.setBounds(300,290,50,40);
        buttonMlt.setBackground(new Color(0xFF9500));
        buttonMlt.setForeground(Color.black);
        add(buttonMlt);

        buttonDiv=new JButton("/");
        buttonDiv.setBounds(360,290,50,40);
        buttonDiv.setBackground(new Color(0xFF9500));
        buttonDiv.setForeground(Color.black);
        add(buttonDiv);

        buttonAdd.addActionListener(this);
        buttonSub.addActionListener(this);
        buttonDiv.addActionListener(this);
        buttonMlt.addActionListener(this);



      

        this.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        double result=0;
        double first=Double.parseDouble(text1.getText());
        double second=Double.parseDouble(text2.getText());

        if(e.getSource()==buttonAdd){
            result=first+second;
        }
        else if(e.getSource()==buttonSub){
            result=first-second;
        }
        else if(e.getSource()==buttonDiv){
            result=first/second;
        }
        else{
            result=first*second;
        }

        text.setText(String.valueOf(result));

//        switch(e.getSource()){
//            case 1:
//
//        }



    }
}
