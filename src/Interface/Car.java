package Interface;

public class Car {
	private Engine engine;
	private MediaClass media = new MediaClass();
	public Car() {
		engine = new EngineClass();
	}
	
	public void newEngine(Engine engine) {
		this.engine = engine;
	}
	
	public void start() {
		engine.start();
	}
	
	public void stop() {
		engine.stop();
	}
	
	public void acc() {
		engine.acc();
	}
	
	public void rpm() {
		engine.rpm();
	}
	
	public void startMusic() {
		media.start();
	}
	
	public void stopmusic() {
		media.stop();
	}
}
