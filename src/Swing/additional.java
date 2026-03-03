package Swing;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class additional  extends JFrame implements ActionListener {
//    JRadioButton,JCheckBox;
    JComboBox combo;

    additional(){

        String country[]={"Nepal","Kathmandu"};

        combo=new JComboBox(country);
        combo.setBounds(10,10,100,40);
        this.add(combo);
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    combo.addActionListener(this);
        this.setSize(400,400);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selected =""+combo.getSelectedItem();
        System.out.println(selected);
        JOptionPane.showMessageDialog(this,"You have selcted"+combo.getSelectedItem());
    }
}
