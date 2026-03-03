package util;

import geometry.Circle;
import geometry.Rectangle;

public class Calculator {
    public static void main(String[] args) {
        Circle c=new Circle(5);
        Rectangle r=new Rectangle(10,5);

        double cArea=Math.PI*Math.pow(c.radius,2);
        int rectArea=r.length*r.breadth;
        System.out.printf("circle : %f      && rectangele : %d",cArea,rectArea);
    }
}
