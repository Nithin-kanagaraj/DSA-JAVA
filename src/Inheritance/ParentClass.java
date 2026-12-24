package Inheritance;

public class ParentClass {
	int age;
	String gender;
	double weight;
	String name;
	
	ParentClass(){
		this.age = 0;
		this.gender = "Not Rainbow";
		this.weight = 100.0;
	}
	ParentClass(int age, String gender, double weight){
		this.age=age;
		this.gender=gender;
		this.weight=weight;
	}
	
	ParentClass(ParentClass obj){
		this.age=obj.age;
		this.gender=obj.gender;
		this.weight=obj.weight;
	}
	public void printname(String name) {
		System.out.println(this.name);
	}
	public void printinfo() {
		System.out.println("Print Something");
	}
}
