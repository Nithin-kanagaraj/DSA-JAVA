package Polymorphism;

public class Square extends Shapes{
	void area() {
		System.out.println("i am in square");
	}
	
	static void ps() {
		System.out.println("i am in square static");
	}
	void playfinal() {
		printin();// final method can be inherited/used, but cannot be overriden
	}
}
