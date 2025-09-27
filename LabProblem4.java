// LAB PROBLEM 4: Multilevel Inheritance
class Color {
    protected String name;

    public Color(String name) {
        this.name = name;
        System.out.println("Color constructor");
    }
}

class PrimaryColor extends Color {
    protected int intensity;

    public PrimaryColor(String name, int intensity) {
        super(name);
        this.intensity = intensity;
        System.out.println("PrimaryColor constructor");
    }
}

class RedColor extends PrimaryColor {
    private String shade;

    public RedColor(String name, int intensity, String shade) {
        super(name, intensity);
        this.shade = shade;
        System.out.println("RedColor constructor");
    }

    public void displayInfo() {
        System.out.println("Color: " + name + ", Intensity: " + intensity + ", Shade: " + shade);
    }
}

public class LabProblem4 {
    public static void main(String[] args) {
        RedColor rc = new RedColor("Red", 80, "Crimson");
        rc.displayInfo();
    }
}
