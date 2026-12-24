package Interface;

public class EngineClass implements Engine{

	@Override
	public void start() {
		System.out.print("Engine starts");		
	}

	@Override
	public void stop() {
		System.out.print("Engine stops");
		
	}

	@Override
	public void acc() {
		System.out.print("Engine accelerates");
		
	}

	@Override
	public void rpm() {
		System.out.print("Engine rotates 1000 time per second");
		
	}

}
