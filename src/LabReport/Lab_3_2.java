package LabReport;

class Rectangle{
   private float length=1.0f;
    private float width=1.0f;
    public Rectangle(float length,float width){
        this.length=length;
        this.width=width;
    }
    public float getLength(){
        return length;
    }
    public void setLength(float length){
        this.length=length;
    }
    public float getWidth(){
        return width;
    }
    public void setWidth(float width){
        this.width=width;
    }
    public float getArea(){
        return length*width;
    }
    public float getPerimeter(){
        return 2*(length+width);
    }
    public String toString(){
        return ("Rectangle [length="+length+"width="+width+"]");
    }

}
public class Lab_3_2 {
    public static void main(String[] args) {
        Rectangle r=new Rectangle(10,20);
        System.out.println(r.getArea());
        System.out.println(r.getPerimeter());
        System.out.println(r.toString());



    }
}
