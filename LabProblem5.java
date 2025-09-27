// LAB PROBLEM 5: Hierarchical Inheritance
class Instrument {
    protected String name;
    protected String material;

    public Instrument(String name, String material) {
        this.name = name;
        this.material = material;
    }

    public void play() {
        System.out.println(name + " is playing...");
    }
}

class Piano extends Instrument {
    private int keys;

    public Piano(String material, int keys) {
        super("Piano", material);
        this.keys = keys;
    }

    @Override
    public void play() {
        System.out.println("Piano with " + keys + " keys is playing...");
    }
}

class Guitar extends Instrument {
    private int strings;

    public Guitar(String material, int strings) {
        super("Guitar", material);
        this.strings = strings;
    }

    @Override
    public void play() {
        System.out.println("Guitar with " + strings + " strings is strumming...");
    }
}

class Drum extends Instrument {
    private String type;

    public Drum(String material, String type) {
        super("Drum", material);
        this.type = type;
    }

    @Override
    public void play() {
        System.out.println("Drum of type " + type + " is beating...");
    }
}

public class LabProblem5 {
    public static void main(String[] args) {
        Instrument[] instruments = {
            new Piano("Wood", 88),
            new Guitar("Metal", 6),
            new Drum("Leather", "Bass Drum")
        };

        for (Instrument i : instruments) {
            i.play();
        }
    }
}
