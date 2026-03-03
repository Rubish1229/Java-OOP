package Chalenges;
public interface Flyable {
    void fly();
}
abstract class Bird implements Flyable{
private String breed;
public Bird(String breed){
    this.breed=breed;
}

}
 class Eagle extends Bird{
     public Eagle()
     {
         super("Eagle");
     }
    @Override
    public void fly() {
        System.out.println("Eagle fly");

    }

}
