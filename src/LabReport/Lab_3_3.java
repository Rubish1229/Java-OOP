package LabReport;
class Employee{
    int id;
    String firstName;
    String lastName;
    int Salary;
    Employee(int id,String firstName,String lastName,int Salary){
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.Salary=Salary;
    }

    public int getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getlastName(){
        return lastName;
    }
    public String getName(){
        return firstName+lastName;
    }
    public int getSalary(){
        return Salary;
    }
    public void setSalary(int Salary){
        this.Salary=Salary;
    }
    public int getAnnualSalary(){
        return Salary*12;
    }
    public int raiseSalary(int percent){
      Salary=Salary+Salary*percent/100;
      return Salary;
    }
    public String toString(){
        return "Employee [id="+id+",name="+firstName+lastName+",salary="+Salary;
    }



}

public class Lab_3_3 {
    public static void main(String[] args) {
        Employee e=new Employee(1,"Rubish","Karmacharya",1000);
        System.out.println(e.getId());
        System.out.println(e.firstName);
        System.out.println(e.lastName);
        System.out.println("raised salary :" +e.raiseSalary(10));
        System.out.println(e.getAnnualSalary());
        System.out.println(e.toString());





    }
}
