package oops.basic;

class Student{
    String name;
    int age;
    
    //Copy Constructor
    Student(Student s2){
	this.name = s2.name;
	this.age = s2.age;
	
    }
	//Non parametrized
    Student(){
	}
     
       //Parametrerized constructor
//     Student(String name, int age){
// 	this.name = name;
// 	this.age = age;
// }

    public void displayInfo(){
	System.out.println("Student:" + this.name + "\nAge:" + this.age);
    }
	
}

public class Basic {
    public static void main(String[] args) {
    Student s1 = new Student();
	s1.name = "Rohit";
	s1.age = 21;
	
	Student s2 = new Student(s1);
	s2.displayInfo();
	
    }
}