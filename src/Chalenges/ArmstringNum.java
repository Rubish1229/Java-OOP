package Chalenges;

public class ArmstringNum {
    public static void fuArmn(int num) {
        int original = num;
        int arm = 0, rem;
        while (num > 0) {
            rem = num % 10;
            arm = arm + (rem * rem * rem);
            num = num / 10;
        }


        if(arm==original)
        {
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("NOOOO !!!");
        }

    }
    public static void main(String[] args) {

        fuArmn(153);

    }
}
