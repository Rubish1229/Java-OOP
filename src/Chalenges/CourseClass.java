package Chalenges;
class Course{
    static int maxCapacity=100;
    String courseName;
    int enrolledStudents;
    String[] arr;
    Course(String courseName)
    {
        this.courseName=courseName;
        this.enrolledStudents=0;
        this.arr=new String[maxCapacity];
    }

    static void setMaxcapacity(int maxCapacity){
        Course.maxCapacity=maxCapacity;
    }
    public void enrollStudent(String studentName){
        arr[enrolledStudents]=studentName;
        enrolledStudents++;
    }

    public void unenrollStudent(String studentName){
        System.out.println("Students removed !");
        enrolledStudents--;
    }

}
public class CourseClass {
    public static void main(String[] args) {

    }
}
