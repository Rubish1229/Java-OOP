package LabReport;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Lab_5_4 extends JFrame implements ActionListener {
    JLabel labelhead, labelFirstName, labelLastName, labelAge, labelAddress, labelGender, labelEmail, labelContact;
    JTextField textFirstName, textSecondName, textAge, textAddress, textGender, textEmail, textContact;
    JButton button;

    public Lab_5_4() {
        this.setLayout(null);
        this.setSize(700, 700);

        labelhead = new JLabel("Personal details");
        labelhead.setBounds(300, 0, 150, 100);
        add(labelhead);

        labelFirstName = new JLabel("First name : ");
        labelFirstName.setBounds(20, 80, 100, 60);
        add(labelFirstName);

        textFirstName = new JTextField();
        textFirstName.setBounds(120, 100, 150, 30);
        add(textFirstName);

        labelLastName = new JLabel("Last name : ");
        labelLastName.setBounds(350, 80, 100, 60);
        add(labelLastName);
        textSecondName = new JTextField();
        textSecondName.setBounds(440, 100, 150, 30);
        add(textSecondName);

        labelAge = new JLabel("Age : ");
        labelAge.setBounds(20, 130, 50, 50);
        add(labelAge);
        textAge = new JTextField();
        textAge.setBounds(120, 150, 150, 30);
        add(textAge);

        labelAddress = new JLabel("Address : ");
        labelAddress.setBounds(20, 180, 90, 50);
        add(labelAddress);
        textAddress = new JTextField();
        textAddress.setBounds(120, 200, 150, 30);
        add(textAddress);

        labelGender = new JLabel("Gender : ");
        labelGender.setBounds(20, 230, 90, 50);
        add(labelGender);
        textGender = new JTextField();
        textGender.setBounds(120, 250, 150, 30);
        add(textGender);

        labelEmail = new JLabel("Email : ");
        labelEmail.setBounds(20, 280, 90, 50);
        add(labelEmail);
        textEmail = new JTextField();
        textEmail.setBounds(120, 300, 150, 30);
        add(textEmail);

        labelContact = new JLabel("Contact : ");
        labelContact.setBounds(20, 330, 90, 50);
        add(labelContact);
        textContact = new JTextField();
        textContact.setBounds(120, 350, 150, 30);
        add(textContact);

        button = new JButton("Submit");
        button.setBounds(300, 500, 100, 30);
        add(button);

        button.addActionListener(this);

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String url = "jdbc:mysql://localhost:3306/report";
        String username = "root";
        String password = "root";

        String firstName = textFirstName.getText();
        String lastName = textSecondName.getText();
        int age = Integer.parseInt(textAge.getText());
        String address = textAddress.getText();
        String gender = textGender.getText();
        String email = textEmail.getText();
        String contact = textContact.getText();

        String message = "First Name: " + firstName + "\n"
                + "Last Name: " + lastName + "\n"
                + "Age: " + age + "\n"
                + "Address: " + address + "\n"
                + "Gender: " + gender + "\n"
                + "Email: " + email + "\n"
                + "Contact: " + contact;

        JOptionPane.showMessageDialog(this, message);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);


            Statement stmt = con.createStatement();

            String sql = "INSERT INTO form (firstName, lastName, age, address, gender, email, contact) VALUES ('"
                    + firstName + "', '" + lastName + "', " + age + ", '" + address + "', '" + gender + "', '" + email + "', '" + contact + "')";

            ResultSet rs = stmt.executeQuery("SELECT * FROM form"); // replace with your actual table name

            System.out.println("----- Stored Data -----");

            while (rs.next()) {
                String fnamex = rs.getString("firstName");
                String lnamex = rs.getString("lastName");
                int agex = rs.getInt("age");
                String addressx = rs.getString("address");
                String genderx = rs.getString("gender");
                String emailx = rs.getString("email");
                String contactx = rs.getString("contact");

                System.out.println(fnamex + " " + lnamex + " | Age: " + agex + " | Address: " + addressx+
                        " | Gender: " + genderx + " | Email: " + emailx + " | Contact: " + contactx);
            }

            stmt.executeUpdate(sql);
            JOptionPane.showMessageDialog(this, "Data inserted into database");

            con.close();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid age input");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "JDBC Driver not found");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }


}
