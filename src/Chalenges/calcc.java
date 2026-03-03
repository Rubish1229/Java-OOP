package Chalenges;

import util.Calculator;

class calculator{
    public int add(int a,int b,int c)
    {
        return a+b+c;
    }
    public int add(int a,int b)
    {
    return a+b;
    }
}
public class calcc {
    public static void main(String[] args) {
        calculator c=new calculator();
        System.out.println(c.add(5,7));
        System.out.println(c.add(1,2,4));
    }
}
