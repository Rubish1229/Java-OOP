package Classwork;
class Rectangle{
    int length;
    int breadth;
    public Rectangle(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
    }

    public int area(){
        return this.length*this.breadth;
    }
}

class Square extends Rectangle{
    public Square(int length){
        super(length,length);
    }
    public int area(){
        return this.length*this.length;
    }
}
public class Methodoverloding {
    public static void main(String[] args) {
        Rectangle r=new Rectangle(2,2);
        System.out.println(r.area());

        Square s=new Square(2);
        System.out.println(s.area());
    }
}
