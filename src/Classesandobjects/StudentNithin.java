package Classesandobjects;

public class StudentNithin {

	public static void main(String[] args) {
		
		Students nithin = new Students();
		Students anandh = new Students();
		Students kn = new Students(133, "nithin", 20);
		Students kn1 = new Students(1331, "nithin1", 201);
		nithin.age = 21; 
		Students nithuu = new Students();
		//Students aravindh = new Students(nithin);
//		nithin.roll = 7376;
//		nithin.name = "Nithin Kanagaraj";
//		nithin.age = 20;
		//Students anandh = new Students(104, "anadha perumal", 20);
		
//		System.out.println(aravindh.roll);
//		System.out.println(aravindh.name);
//		System.out.println(aravindh.age);
		System.out.println(kn.roll);
		System.out.println(kn.name);
		System.out.println(kn.age);
		System.out.println(kn1.roll);
		System.out.println(kn1.name);
		System.out.println(kn1.age);
		System.out.println(nithuu.roll);
		System.out.println(nithuu.name);
		System.out.println(nithuu.age);
		
//		nithin.greet();
//		System.out.println();
//		anandh.greet();
		final int num = 20;
		//num = 30;
		final Students hs = new Students();
		hs.name = "Developer";
		Integer a = 40;
		a=10;
		System.out.println(a);
		System.out.println(hs.name);
		System.out.println(nithin);
		fun();

	}
	static void fun() {
		StudentNithin main = new StudentNithin();
		main.greet();
	}
	 void greet() {
		System.out.print("Hellow World");
	}
}
