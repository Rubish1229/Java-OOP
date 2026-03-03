package Classwork;

abstract class Monkey{
    abstract public void jump();
    abstract public void bite();
}
interface BasicAnimal{
   public void eat();
    public void sleep();
}
class Human extends Monkey implements BasicAnimal{
     public void jump(){
        System.out.println("JUMP");
    }
     public void bite(){
         System.out.println("Bite");
     }
    public void eat(){
        System.out.println("Eat");
    }
    public void sleep(){
        System.out.println("SLeep");
    }

}


public class abstractEg2 {
    public static void main(String[] args) {
BasicAnimal b=new Human();
b.eat();
b.sleep();
    }
}
