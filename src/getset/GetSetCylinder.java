package getset;

//crate a class cylinder and use getters and setters to set its height and radius
//also its volume and total surface area
//import java.awt.*;
import java.util.*;
class Cylinder {
    private int radius;
    private int height;

    public Cylinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public double Volume() {
        return 4 * Math.PI * radius * radius;
    }

    public double Tsa() {
        return 4 * Math.PI * radius * radius + 2 * Math.PI * radius * height;
    }
}
    //reactangle
    class Rectangle{
        private int length;
        private int breadth;
        public Rectangle()
        {
            this.length=4;
            this.breadth=5;
        }

        public Rectangle(int length,int breadth){
            this.length=length;
            this.breadth=breadth;
        }
        public int getLength()
        {

            return length;
        }
        public int getBreadth()
        {
            return breadth;
        }


    }





public class GetSetCylinder {
    public static void main(String[] args) {
        Cylinder cy=new Cylinder(10,12);  //from constructor
//    cy.setHeight(1);
//    cy.setRadius(1);
        System.out.println("Cylinder height ::"+cy.getHeight());
        System.out.println("Cylinder radiu ::"+cy.getRadius());

        System.out.println("Volume::"+cy.Volume());
        System.out.println("Surface area::"+cy.Tsa());

        Rectangle r=new Rectangle();
        System.out.println(r.getLength());

    }
}