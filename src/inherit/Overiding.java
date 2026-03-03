package inherit;

class Base{
    String name;
    public void method1(){
        System.out.println("Base class method-1");
    }
    public void method2(){
        System.out.println("Base class method-2");
    }
}

class Derived extends Base{

    public void method1(){
        System.out.println("Derived class method-1");
    }
    public void method3()
    {
        System.out.println("Derived class method-3");
    }
}

public class Overiding {
    public static void main(String[] args) {
        //method overiding
//    Base b=new Base();
//    b.method1();
//    Derived d=new Derived();
//    d.method1();

        //Dynamic memory dispatch

        Base b=new Derived();
        b.method1();
        b.method2();
//        b.method3();  Not allowed
    }
}
