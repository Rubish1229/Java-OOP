    package Chalenges;

    class Vehicles{
        public  void service(){
            System.out.println("Vehicle service");


        }
    }
    class Car extends Vehicles{
        @Override
        public void service() {
            System.out.println("Car service!!!");
        super.service();

        }

    }
    public class Overridding {
        public static void main(String[] args) {
        Vehicles v=new Vehicles();
        v.service();
        Car c=new Car();
        c.service();
        }
    }
