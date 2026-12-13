package oops.multilevel;

class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }
}

class Triangle extends Shape {
    int sides;
    int base;
    int height;

    Triangle(String name, int sides, int base, int height) {
        super(name);
        this.sides = sides;
        this.base = base;
        this.height = height;
    }

    public void displayTriangle() {
        System.out.println("Shape: " + name);
        System.out.println("Sides: " + sides);
        System.out.println("Base: " + base);
        System.out.println("Height: " + height);
        System.out.println("Area: " + (0.5 * base * height));
    }
}

class EquilateralTriangle extends Triangle {
    int side;

    EquilateralTriangle(String name, int sides, int base, int height, int side) {
        super(name, sides, base, height);
        this.side = side;
    }

    public void display() {
        displayTriangle();
        System.out.println("Equal Side: " + side);
        System.out.println("Perimeter: " + (3 * side));
    }
}

public class Multilevel {
    public static void main(String[] args) {
        EquilateralTriangle t1 = new EquilateralTriangle("Triangle", 3, 6, 5, 6);

        t1.display();
    }
}