package Singleton;

public class Singleton1 {
	
	private String name;
	private String id;
	
	private static Singleton1 instance;
	
	private Singleton1(String name, String id) {
		this.name=name;
		this.id=id;
	}
	public Singleton1 getinstance() {
		if(instance != null) return new Singleton1(name, id);
		return instance;
	}
}
