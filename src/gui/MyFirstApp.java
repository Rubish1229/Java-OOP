package gui;
import java.awt.*;
public class MyFirstApp extends Frame{

    MyFirstApp(){
        setLayout(null);// hami afai garxam

        setSize(800,900); //size of window

        setVisible(true);

        setTitle("First Application");

        Button b=new Button("Click");  //button created using association
        b.setBounds(350,450,80,50); //button loc and size

        add(b);

    }
}
