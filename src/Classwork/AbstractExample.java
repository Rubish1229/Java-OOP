package Classwork;

abstract class Pen{
    abstract public void write();
    abstract public void refill();
}

class fountainPen extends Pen{
    @Override
    public void write() {
        System.out.println("Write method");
    }
    public void refill(){
        System.out.println("Refill method");

    }
    public void changeNib()
    {
        System.out.println("Change nib");
    }
}

public class AbstractExample {
    public static void main(String[] args) {
    fountainPen p=new fountainPen();
    p.changeNib();
    }
}
