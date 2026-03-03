package Classwork;

class Fuction1 implements Runnable{
    public void run(){
        int i=0;
        while(i<10){
            System.out.println("1 1 1");
            System.out.println("2 2 2");
            i++;
        }
    }
}


class Fuction2 implements Runnable{
    public void run(){
        int i=0;
        while(i<10){
            System.out.println("3 3 3");
            System.out.println("4 4 4");
            i++;
        }
    }
}

public class ThreadInterfaceExample {
    public static void main(String[] args) {
        Fuction1 f1=new Fuction1();
        Thread t1=new Thread(f1);
        t1.start();

        Fuction2 f2=new Fuction2();
        Thread t2=new Thread(f2);
        t2.start();


    }
}
