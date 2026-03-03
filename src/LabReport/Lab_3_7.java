package LabReport;

abstract class Student{
    abstract public void takeExam();

}
class PhdStudent extends Student{
    @Override
    public void takeExam() {
        System.out.println("Phd student takes exam by A final defense presentation");
    }

}


class GradStudent extends Student{
    public void takeExam(){
        System.out.println("Graduate student takes exam in written paper");
    }
}
public class Lab_3_7 {
    public static void main(String[] args) {
        PhdStudent p=new PhdStudent();
       p.takeExam();

        GradStudent g =new GradStudent();
        g.takeExam();
    }


}
