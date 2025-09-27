// LAB PROBLEM 2: Constructor Chaining
class Phone {
    protected String brand;
    protected String model;

    public Phone() {
        System.out.println("Phone default constructor");
    }

    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        System.out.println("Phone parameterized constructor");
    }
}

class SmartPhone extends Phone {
    private String operatingSystem;

    public SmartPhone(String brand, String model, String os) {
        super(brand, model); // call parent constructor
        this.operatingSystem = os;
        System.out.println("SmartPhone constructor");
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Model: " + model + ", OS: " + operatingSystem);
    }
}

public class LabProblem2 {
    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone("Apple", "iPhone 15", "iOS");
        sp.displayInfo();
    }
}

