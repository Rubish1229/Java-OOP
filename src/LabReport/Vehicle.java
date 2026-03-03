package LabReport;
// Vehicle.java
public class Vehicle {

    private String name;
    private int engineCC;
    private String model;

    // Constructor
    public Vehicle(String name, int engineCC, String model) {
        this.name = name;
        this.engineCC = engineCC;
        this.model = model;
    }

    // Getters and setters
    public String getName() {
        return name;  }
    public void setName(String name) {
        this.name = name;
    }

    public int getEngineCC() {
        return engineCC;
    }
    public void setEngineCC(int engineCC) {
        this.engineCC = engineCC;
    }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    // Static nested class version
    public static class StaticOwner {
        private String ownerName;
        private String cnic;
        private String phone;

        public StaticOwner(String ownerName, String cnic, String phone) {
            this.ownerName = ownerName;
            this.cnic = cnic;
            this.phone = phone;
        }

        public String getOwnerName() { return ownerName; }
        public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

        public String getCnic() { return cnic; }
        public void setCnic(String cnic) { this.cnic = cnic; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public void display() {
            System.out.println("Owner Name: " + ownerName + ", CNIC: " + cnic + ", Phone: " + phone);
        }
    }

    // Non-static inner class version
    public class Owner {
        private String ownerName;
        private String cnic;
        private String phone;

        public Owner(String ownerName, String cnic, String phone) {
            this.ownerName = ownerName;
            this.cnic = cnic;
            this.phone = phone;
        }

        public String getOwnerName() { return ownerName; }
        public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

        public String getCnic() { return cnic; }
        public void setCnic(String cnic) { this.cnic = cnic; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public void display() {
            System.out.println("Owner Name: " + ownerName + ", CNIC: " + cnic + ", Phone: " + phone);
        }
    }

    //  Method to override using anonymous class
    public void showDetails() {
        System.out.println("Vehicle: " + name + ", Engine CC: " + engineCC + ", Model: " + model);
    }



    public static void main(String[] args) {

        // Creating Vehicle object
        Vehicle v1 = new Vehicle("BMW", 1800, "Corolla");

        // Using static inner class
        StaticOwner staticOwner = new StaticOwner("Elon Musk", "3232322-3", "03001234567");
        staticOwner.display();

        // Using non-static inner class
        Vehicle.Owner owner = v1.new Owner("Mukesh Ambani", "98765-4321098-7", "03111222333");
        owner.display();

        //  Override method with anonymous inner class
        Vehicle v2 = new Vehicle("Porsche", 1600, "Civic") {
            @Override
            public void showDetails() {
                System.out.println("Anonymous Vehicle: Porsche Civic, Engine: 1600cc");
            }
        };
        v2.showDetails();



    }
}
