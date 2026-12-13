package oops.poly;

//Function Overloading
class Student {
	String name;
	int age;
	char grade;

	Student(String name, int age, char grade) {
		this.name = name;
		this.age = age;
		this.grade = grade;
	}

	public void displayInfo(String name, int age) {
		System.out.println(name + "\t" + age);
	}

	public void displayInfo(String name, char grade) {
		System.out.println(name + "\t" + grade);
	}

	public void displayInfo(String name, int age, char grade) {
		System.out.println(name + "\t" + age + "\t" + grade);
	}

}

public class Poly {
	public static void main(String[] args) {
		Student s1 = new Student("Pratik", 21, 'A');
		s1.displayInfo(s1.name, s1.age, s1.grade);
	}
}
