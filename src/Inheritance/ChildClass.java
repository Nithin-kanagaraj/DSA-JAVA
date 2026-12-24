package Inheritance;

public class ChildClass extends ParentClass{
	
	int height;
	String color;
	String language;
	int roll;
	
	ChildClass(){
		this.height=0;
		this.color="ChocolateBrown";
		this.language="eleyy";
	}
	
	ChildClass(int age, String gender, double weight, int height, String color, String language){
		super(age, gender, weight);
		this.height=height;
		this.color=color;
		this.language=language;
		this.roll=height;
	}
	
 //	ChildClass(int age, int height, String color, String language){
//		super(age);
//		this.height=height;
//		this.color=color;
//		this.language=language;
//	}
	
	public void printinfo() {
		System.out.println("i am inside the child class");
		System.out.println(this.height+" "+this.gender+ " "+ this.age);
		
	}
}
