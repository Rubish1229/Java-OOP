package Classwork;

class constructor implements Runnable{

    public void run(){
        System.out.println("Run method");
    }

}
public class ThreadConstructorEg {
    public static void main(String[] args) {
        constructor c=new constructor();
        Thread t=new Thread(c,"Dog");
        t.start();
        System.out.println(t.getId()+ " "+t.getName() );

    }
}
