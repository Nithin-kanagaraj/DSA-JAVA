package Singleton;

public class Singleton {
	// singleton class- a class with only one object.
	//if constructor is made private it can only be used inside the class
	String name;
	int age;
	private Singleton() {
		
	}
	// making this instance private is important because, in another class we can set Singleton.instance = null
	//and create a one more object. this make 2 objects. To avoid this make it private.
	//not depended on object, only one object is created in the memory,so instance is static.
	private static Singleton instance;
	
	public static Singleton getinstance() {
		if(instance == null) {
			instance = new Singleton();
		}
		return instance;
	}
}
