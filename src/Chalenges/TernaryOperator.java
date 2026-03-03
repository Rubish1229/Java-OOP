package Chalenges;

import com.sun.security.jgss.GSSUtil;

//WAp to categorize as high moderate, low using ternary operator
public class TernaryOperator {
    public static void main(String[] args) {
        int score=50;
        String res=(score>80)?"High":
                (score>50&&score<80)?"moderate":
                        "LOW";
        System.out.println("result : " +res);
    }
}
