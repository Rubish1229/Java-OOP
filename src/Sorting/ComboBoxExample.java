package Sorting;

import javax.swing.*;

public class ComboBoxExample extends JFrame {
    ComboBoxExample(){
        String country[]={"Nepal","India","China"};
        JComboBox j=new JComboBox(country);
        j.setBounds(50,50,100,100);
        add(j);
        setLayout(null);
        setSize(400,400);
        setVisible(true);
    }
}
