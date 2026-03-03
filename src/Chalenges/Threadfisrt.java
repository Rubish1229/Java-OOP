package Chalenges;

class thread1 extends Thread{
    private int num;
    @Override
    public void run() {
        for(int i=0;i<10;i++)
        {
            System.out.println(i+" "+num);
        }
    }
    public thread1(int num)
    {
        this.num=num;
    }
}
public class Threadfisrt {
    public static void main(String[] args) {
        thread1 t1=new thread1(1);
        thread1 t2=new thread1(2);
        t1.start();
        t2.start();
    }
}
