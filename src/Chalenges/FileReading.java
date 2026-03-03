package Chalenges;

import java.io.FileReader;
import java.io.IOException;

public class FileReading {
    public static void main(String[] args) {
        String fileName="java.txt";
        try(FileReader reader=new FileReader(fileName)){{
            int read=0;
            do {
            read=reader.read();
                System.out.println((char)read);
            }while(read!=0);
            }
        }
        catch (IOException e)
        {
            System.out.println("inut oupt exception found!!");
        }
    }
}
