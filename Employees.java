package project1;
public class Employees {
	int empid;
	String name;
	double salary;
	static int empcount;
	public Employees(int empid,String name,double salary) {
		this.empid=empid;
		this.name=name;
		this.salary=salary;
		empcount++;
	}
	double calculatesalary() {
		double hra=salary*0.2;
		double da=salary*0.1;
		return salary+hra+da;
	}
	void display() {
		System.out.println(empid);
		System.out.println(name);
		System.out.println(salary);
		System.out.println(calculatesalary());
		
	}
}
 class Demo{
	public static void main(String[] args) {
		Employees e1=new Employees(101,"DARSHAN",500000);
		Employees e2=new Employees(102,"HARSHITH",300000);
		Employees e3=new Employees(103,"CHANDAN",100000);
		Employees e4=new Employees(104,"SHRIHARI",100000);
		e1.display();
		e2.display();
		e3.display();
		e4.display();
		
	}
 }
	
