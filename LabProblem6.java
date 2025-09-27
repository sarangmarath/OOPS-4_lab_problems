// LAB PROBLEM 6: Using super in overridden methods
class Box {
    public void pack() {
        System.out.println("Packing the box...");
    }

    public void unpack() {
        System.out.println("Unpacking the box...");
    }
}

class GiftBox extends Box {
    @Override
    public void pack() {
        super.pack(); // preserve parent functionality
        System.out.println("Adding gift wrapping...");
    }

    @Override
    public void unpack() {
        super.unpack();
        System.out.println("Removing gift wrapping...");
    }
}

public class LabProblem6 {
    public static void main(String[] args) {
        GiftBox gb = new GiftBox();
        gb.pack();
        gb.unpack();
    }
}
