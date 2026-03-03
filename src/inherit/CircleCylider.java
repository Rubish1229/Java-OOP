package inherit;

class Circle{
    int radius;
    public Circle(int r){
        System.out.println("Circle class constructor");
        this.radius=r;
    }

    public double area(){
        return Math.PI*this.radius*this.radius;
    }
}
class Cylinder extends Circle{
    int height;
    public Cylinder(int r,int h)
    {
        super(r);
        System.out.println("Cylinder class constructor");
        this.height=h;
    }

    public double volume(){
        return Math.PI*this.radius*this.radius*this.height;
    }
}

public class CircleCylider {
    public static void main(String[] args) {
//        Circle obj1=new Circle(5);
//        System.out.println(obj1.area());

        Cylinder obj2=new Cylinder(12,4);


    }
}
