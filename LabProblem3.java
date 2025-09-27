// LAB PROBLEM 3: Method Overriding
class Bird {
    public void fly() {
        System.out.println("Some bird is flying...");
    }
}

class Penguin extends Bird {
    @Override
    public void fly() {
        System.out.println("Penguins cannot fly, they swim!");
    }
}

class Eagle extends Bird {
    @Override
    public void fly() {
        System.out.println("Eagle soars high in the sky!");
    }
}

public class LabProblem3 {
    public static void main(String[] args) {
        Bird[] birds = { new Bird(), new Penguin(), new Eagle() };

        for (Bird b : birds) {
            b.fly(); // polymorphism at work
        }
    }
}

