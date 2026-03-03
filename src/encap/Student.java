package encap;

public class Student {
   private int roll;
    private String name;
    private String address;
    static String colname;

    public Student(int roll, String name, String address) {
        this.roll = roll;
        this.name = name;
        this.address = address;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        if(roll>1000 && roll<2000)
        this.roll = roll;
        else {
            this.roll=0;
            System.out.println("invalid roll no");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public static String getColname() {
        return colname;
    }

    public static void setColname(String colname) {
        Student.colname = colname;
    }
}
