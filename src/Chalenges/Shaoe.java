package Chalenges;

abstract public class Shaoe {
   abstract public double calArea();

}
class Circle extends Shaoe {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calArea() {
        return Math.PI * Math.pow(radius, 2);
    }
}

 class Square extends Shaoe{
    double side;

    public Square(double side){
        this.side=side;
    }

    public double getSide() {
        return side;
    }

    @Override
    public double calArea() {
        return side*side;
}
}

