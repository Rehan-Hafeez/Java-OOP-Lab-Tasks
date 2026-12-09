import java.util.Scanner;

// Base class
class Computer {
    protected int wordSize;       // In bits
    protected int memorySize;     // In megabytes
    protected int storageSize;    // In megabytes
    protected double speed;       // In megahertz

    // Default constructor
    public Computer() {
        wordSize = 0;
        memorySize = 0;
        storageSize = 0;
        speed = 0.0;
    }

    // Parameterized constructor
    public Computer(int wordSize, int memorySize, int storageSize, double speed) {
        this.wordSize = wordSize;
        this.memorySize = memorySize;
        this.storageSize = storageSize;
        this.speed = speed;
    }

    public void display() {
        System.out.println("Word Size: " + wordSize + " bits");
        System.out.println("Memory Size: " + memorySize + " MB");
        System.out.println("Storage Size: " + storageSize + " MB");
        System.out.println("Speed: " + speed + " MHz");
    }
}

// Laptop inherits Computer
class Laptop extends Computer {
    private double length;
    private double width;
    private double height;

    // Default constructor
    public Laptop() {
        super();
        length = 0.0;
        width = 0.0;
        height = 0.0;
    }

    // Parameterized constructor
    public Laptop(int wordSize, int memorySize, int storageSize, double speed,
                  double length, double width, double height) {
        super(wordSize, memorySize, storageSize, speed);
        this.length = length;
        this.width = width;
        this.height = height;
    }

    @Override
    public void display() {
        System.out.println("\n--- Laptop Details ---");
        super.display();
        System.out.println("Length: " + length + " cm");
        System.out.println("Width: " + width + " cm");
        System.out.println("Height: " + height + " cm");
    }
}

public class Main {
    public static void main(String[] args) {
        // Object created using the default constructor
        Computer computer1 = new Computer();
        System.out.println("--- Default Computer ---");
        computer1.display();

        // Object created using the parameterized constructor
        Computer computer2 = new Computer(64, 8192, 512000, 3200.0);
        System.out.println("\n--- Parameterized Computer ---");
        computer2.display();

        // Laptop object using the default constructor
        Laptop laptop1 = new Laptop();
        System.out.println("\n--- Default Laptop ---");
        laptop1.display();

        // Laptop object using the parameterized constructor
        Laptop laptop2 = new Laptop(64, 16384, 1000000, 3600.0,
                                    35.5, 24.0, 2.0);
        laptop2.display();
    }
}
