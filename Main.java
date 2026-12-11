package project2;
class Employee{
	int empId;
	Employee(int empId){
		this.empId=empId;
	}
}
class Manager extends Employee{
	String department;
	Manager(int empId,String department){
		super(empId);
		this.department=department;
		
	}
}
class SeniorManager extends Manager{
	int teamsize;
	SeniorManager(int empId,String department,int teamsize){
		super(empId,department);
		this.teamsize=teamsize;
	}
	void display()
	{
		System.out.println("Employee ID: "+empId);
		System.out.println("Department : "+department);
		System.out.println("Teamsize: "+teamsize);
		
		
	}
}
public class Main {

	public static void main(String[] args) {
		SeniorManager s= new SeniorManager(10,"Automobile",4);
		s.display();

	}

}
