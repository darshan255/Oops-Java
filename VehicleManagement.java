package project2;
class Vehicle{
	String VehicleNumber;
	Vehicle(String VehicleNumber){
		this.VehicleNumber=VehicleNumber;
	}
	void display() {
		System.out.println("vehicle Number is: "+VehicleNumber);
	}
}
class Car extends Vehicle{
	String fueltype;
	Car(String VehicleNumber,String fueltype){
		super(VehicleNumber);
		this.fueltype=fueltype;
		
	}
	void display() {
		super.display();
		System.out.println("Fuel Type is: "+fueltype);
		
	}
}
public class VehicleManagement {

	public static void main(String[] args) {
		Car c1=new Car("KA06HG3232","PETROL");
		c1.display();

	}

}
