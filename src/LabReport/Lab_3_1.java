package LabReport;

class Circle{
    private double radius=1.0;
    private String color="red";


    Circle(){
        System.out.println("Constuctor 1");
    }
    Circle(double radius){
        System.out.println("constructor 2"+radius);
    }
    public double getRadius(){
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double getArea(){
        return Math.PI*radius*radius;
    }
    public double getCircumference(){
        return 2*Math.PI*radius;
    }
    public String toString(){
        return "Circle [radius = "+radius+"]";
    }

}
public class Lab_3_1 {
    public static void main(String[] args) {

        Circle c =new Circle();

        System.out.println(c.getRadius()) ;
        System.out.println(c.getArea());
        System.out.println(c.toString());

    }
}
