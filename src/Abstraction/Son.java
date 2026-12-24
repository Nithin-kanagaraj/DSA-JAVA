package Abstraction;

public class Son extends Parent{
	
	Son(int a){
		this.a = a;
	}

	@Override
	void child() {
		System.out.println("i am your son");
	}

	@Override
	void partner() {
		System.out.println("i am your daughter");
	}

}
