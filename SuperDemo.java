package project1;
class  Animal {
	 String name="Animal name";
	 void sound() {
		 System.out.println("Animal makes sound");	
		 }
}
class Dog extends Animal{
	 String name="Honey";
	 void sound() {
		 System.out.println("Bow Bow");
	 }
	 void display() {
		 System.out.println(super.name);
		 super.sound();
		 System.out.println(name);
		 sound();
		 
	 }
}

public class SuperDemo {

	public static void main(String[] args) {
		 Dog d=new Dog();
		 d.display();
	}

}
