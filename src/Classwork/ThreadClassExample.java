package Classwork;

class THread1 extends Thread{
    public void run()
    {
        int i=0;

        while(i<10)
        {
        System.out.println("1");
        System.out.println("2");
        i++;
        }
}}

    class THread4 extends Thread {
        public void run() {
            int i = 0;

            while (i < 10) {
                System.out.println("3");
                System.out.println("4");
                i++;
            }
        }
    }

public class ThreadClassExample {
    public static void main(String[] args) {
        THread1 t1=new THread1();
        THread4 t2=new THread4();
        t1.start();
        t2.start();
    }
}
