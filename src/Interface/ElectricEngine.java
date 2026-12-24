package Interface;

public class ElectricEngine implements Engine{

	@Override
	public void start() {
		System.out.print("Eleectric Engine starts");		
		
	}

	@Override
	public void stop() {
		System.out.print("Eleectric Engine stops");
		
	}

	@Override
	public void acc() {
		System.out.print("Eleectric Engine acclerates");
		
	}

	@Override
	public void rpm() {
		System.out.print("Eleectric Engine rpm is low compared to power engines");
		
	}

}
