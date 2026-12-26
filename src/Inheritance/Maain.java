package Inheritance;

public class Maain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//parent class can access the parent properties
		ParentClass parent = new ParentClass();
		System.out.println(parent.age);
		parent.printinfo();
		
		//child class can access both parent and child properties
		ChildClass child1 = new ChildClass(21, "male", 55.0, 186, "brown", "english");
		System.out.println(child1.age + " " + child1.language);
		child1.printinfo();
		
		//parent reference and child object
		ParentClass parent1 = new ChildClass(25, "female", 55.0, 171, "brown", "english");
		System.out.println(parent1.gender);
		// System.out.println(parent1.language); though the object is of type child
		// access to properties is determined by the reference type not the object
		parent1.printinfo();
		//Reference type decides what you can access.
		//Actual object type decides which overridden method executes.
		
		Dog d = new Dog();
		d.sound();
		
		ChildOne c1 = new ChildOne("pattakaran", "kanagaraj", "Vidhya", "No one", 3, 0, "Namakkal");
		System.out.println(c1.familyMembers);
		System.out.println(c1.siblings);
		
		ChildOne child11 = new ChildOne("pattakaran kulam", "sk", "vv", "Single", 4, 00, "Nkl");
		System.out.println(child11);
		
	}
}
