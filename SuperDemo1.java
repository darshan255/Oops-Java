package project2;
class Person{
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
		
	}
	void displayPerson() {
		System.out.println("Name:"+name);
		System.out.println("Age: "+age);
	}
}
class Student extends Person{
	int rollnum;
	String course;
	Student(String name,int age,int rollnum,String course){
		super(name,age);
		this.rollnum=rollnum;
		this.course=course;
		
	}
	void display() {
		displayPerson();
		System.out.println("Rollnum: "+rollnum);
		System.out.println("Course: "+course);
		
	}
	
}

public class SuperDemo1 {

	public static void main(String[] args) {
		Student s1=new Student("Darshan",20,10,"Java");
		s1.display();
		

	}

}
