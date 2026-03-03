package inherit;

class Rectangle{
    int length;
    int breadth;
    int area;
    public Rectangle(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
        setArea();

    }
    public int perimeter()
    {
        return 2*(this.length+this.breadth);
    }
    public int getArea()
    {
        return area;
    }

    public void setArea()
    {
        this.area=this.length*this.breadth;
    }


}

class Cuboid extends Rectangle{
    int height ;

    public Cuboid(int height,int length,int breadth){
        super(length,breadth);
        this.height=height;
        setArea();
    }
    @Override
    public int perimeter()
    {
        return 4*(this.length+this.breadth+this.height);
    }
    @Override
    public  int getArea()
    {
        return area;
    }
    public void setArea()
    {
        this.area=this.length+this.breadth+this.height;
    }

}
public class RectangleCuboid {
    public static void main(String[] args) {

        Rectangle rect=new Rectangle(5,5);
        System.out.println(rect.perimeter());
        System.out.println("Area of rectangeleis:"+rect.getArea());

        System.out.println("----------------");
        Cuboid cub=new Cuboid(5,6,8);
        System.out.println(cub.perimeter());
        System.out.println("Area of cuboid is"+cub.getArea());
        }
}
