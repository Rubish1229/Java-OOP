package Game;
import java.util.*;
import java.util.Random;

class Game{
    int userNum,ranNum,guessCount=0;
    Scanner sc=new Scanner(System.in);
    public Game()
    {
        Random ran=new Random();
        this.ranNum=ran.nextInt(100)+1;
    }
    public void userInput()
    {

        System.out.println("Guess a number:");
        userNum=sc.nextInt();
    }




    public int getGuessCount()
    {
        return guessCount;
    }
    public void setGuessCount(int guessCount)
    {
        this.guessCount=guessCount;
    }

    public boolean isCorrect(){
        guessCount++;
     if(userNum==ranNum){
         System.out.format("Congratulations!. You have gussed randomnumber :%d  at %d attempts",ranNum,guessCount);
            return true;
     }
     else if(userNum >ranNum){
         System.out.println("YOur guess is too high..Guess a low number");

     }
     else {
         System.out.println("Your guess is too low...Guess a higher number");

     }
         return false;
}
}

public class GuessGame {
    public static void main(String[] args) {
        boolean correct=false;

        Game g=new Game();
      while(!correct){
            g.userInput();
            correct=g.isCorrect();
        }
    }
}
