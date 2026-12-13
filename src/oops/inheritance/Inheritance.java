package oops.inheritance;

class Shape{
	String name;
	int sides;

	Shape(String name, int sides){
		this.name = name;
		this.sides = sides;
	}
}

class Circle extends Shape{
	int radius;

	Circle(int radius, String name, int sides){
		super(name, sides);
		this.radius = radius;
		
	}

	public void display(){
		System.out.println("Shape: " + name);
		System.out.println("sides: " + sides);
		System.out.println("radius: " + radius);
		System.out.println("Area: " + (3.14)*radius*radius); 
}
	
	
	
}

public class Inheritance {
    public static void main(String[] args) {
        Circle c1 = new Circle(4, "Circle", 0);
	c1.display();
    }
}
