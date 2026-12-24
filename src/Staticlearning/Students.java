package Staticlearning;

public class Students {
	static int id;
	static String name;
	int a = 14;
	
	// this is called static block used to initialize the static variable once when the class is loaded
	static {
		System.out.println("i am inside a static block");
		id=133;
		name = "NITHIN";
	}
	
	public static void main(String[] args) {
		Students s1 = new Students();
//		System.out.println(s1.id + " "+ s1.name);
//		
//		Students.id +=1;
//		
//		System.out.println(s1.id + " "+ s1.name);
//		Students s2 = new Students();
		//System.out.println(s2.id + " "+ s2.name);
		System.out.println(s1.a);
		System.out.println(s1);
	}
}
