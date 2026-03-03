package Practise;

import org.w3c.dom.ls.LSOutput;

class Animal{
    String name;
    String color;
    public void eat(){
        System.out.println("Parent class");
    }
}
class Cow extends Animal{
     @Override
    public void eat(){
         System.out.println("Base class");
     }
}
public class Inherit {
    public static void main(String[] args) {
        Animal a=new Cow();
        a.eat();

        if(a instanceof Animal){
            Cow c=(Cow) a;
            c.eat();
        }
    }
}
