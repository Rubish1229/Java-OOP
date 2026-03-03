package Classwork;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Filehandling {
    public static void main(String[] args) throws IOException {

        //creating a file
//        File f1=new File("ok.txt");

//        f1.createNewFile();

        //write in a file
//        FileWriter fr=new FileWriter("ok.txt");
//        fr.write("I am a programmer");
//        fr.close();


        //reading a file
//        File myFile=new File("ok.txt");
//        Scanner sc=new Scanner(myFile);
//        while(sc.hasNextLine()){
//            String line=sc.nextLine();
//            System.out.println(line);
//        }
//        sc.close();
//

//        /deleting a file
        File myFile=new File("helo.txt");
        if(myFile.delete()){
            System.out.println("deleted file : "+ myFile);
        }
        else{
            System.out.println("File not found!");
        }

    }

}
