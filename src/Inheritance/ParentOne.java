package Inheritance;

public class ParentOne {
	private String familyName;
	String father;
	String mother;
	String siblings;
	
	
	public ParentOne(){
		
	}
	public ParentOne(String familyName, String father, String mother, String siblings) {
		this.familyName = familyName;
		this.father = father;
		this.mother = mother;
		this.siblings = siblings;
	}
	
	public ParentOne(ParentOne old) {
		this.familyName = old.familyName;
		this.father = old.father;
		this.mother = old.mother;
		this.siblings = old.siblings;
	}

	public void profession() {
		System.out.print("Employeess");
	}
	
	public String toString() {
		return "familyName: "+ familyName + "father: " + father + "mother: "+mother+"Siblings : "+siblings;
	}
}
