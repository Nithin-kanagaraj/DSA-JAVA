package Inheritance;

public class ChildOne extends ParentOne{
	int familyMembers;
	int car;
	String location;


	public ChildOne(String fn, String f, String m, String s,int fm, int car, String location) {
		super(fn, f, m, s); // calls the parent class constructor
		this.familyMembers = fm;
		this.car = car;
		this.location = location;
	}

	public ChildOne(ChildOne old) {
		super(old);
		this.familyMembers = old.familyMembers;
		this.car = old.car;
		this.location = old.location;
	}
	@Override
	public void profession() {
		// TODO Auto-generated method stub
		super.profession();
	}
	public String toString() {
		return super.toString() + " familyMembers: "+ familyMembers + "car: "+car+"location: "+location;
	}
}