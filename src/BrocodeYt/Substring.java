package BrocodeYt;

import java.util.Scanner;

public class Substring {
    static void main() {

        Scanner sc=new Scanner(System.in);
        String username;
        String domain;
        System.out.println("Enter email : ");
        String email=sc.nextLine();

        if(email.contains("@")){
             username=email.substring(0,email.indexOf("@"));
            domain=email.substring(email.indexOf("@")+1);

            System.out.println("email : "+email);
            System.out.println("username : "+username);
            System.out.println("Domain : "+domain);
        }

    }
}
