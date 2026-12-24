package Classesandobjects;

public class Man {
	String name;
	int count;
	String category;
	
	Man(String name){
		this.name=name;
	}
	Man(String name, int count, String category){
		this.name=name;
		this.count=count;
		this.category=category;
	}
	public void method1() {
		System.out.println("The warrior has batteled in five wars");
	}
	
	public String toString() {
		return "Name: " + this.name + " count: " + this.count + " category: " + this.category;
	}
}