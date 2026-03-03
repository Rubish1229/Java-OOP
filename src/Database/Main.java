package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main
{
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/oop";
        String username="root";
        String pass="root";


        try {
            //step-1 - register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Step 2 - Create a connection object
            Connection con= DriverManager.getConnection(url,username,pass);

            if(con!=null)
            {
                System.out.println("Database connected!");
            }

            //Step 3 - Create a statement
            Statement st= con.createStatement();

//            //step 4 - execute the query
//            String query="insert into student values(3,'sham',1)";
//            int nor=st.executeUpdate(query);
//
//            if(nor>0)
//            {
//                System.out.println("1 row inserted successfully!");
//            }

            String query="select * from student";
            ResultSet rs=st.executeQuery(query);
            System.out.println("Roll | Name | Age");

            while(rs.next()){
                int roll=rs.getInt(1);
                String name=rs.getString(2);
                int age=rs.getInt(3);

                System.out.println(roll+" | "+name+" | "+age);
            }




//            step 5-> close the connection
            con.close();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
