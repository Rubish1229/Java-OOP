package Chalenges;

public class Employee {
    private String name;
    private int age;
    private double salary;

    public Employee(double salary, String name, int age) {
        this.salary = salary;
        this.name = name;
        this.age = age;
    }
    public double getSalary()
    {
        return salary;
    }
    public void setSalary(double salary)
    {
              this.salary=salary;
    }

    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name=name;
    }

    public int getAge(){
        return age;
    }
    public void setAge()
    {
        this.age=age;
    }

    String getdisplayEmp(){
        return "name:"+name +
                "age:"+age+
                ",salary:"+salary;
    }

}


