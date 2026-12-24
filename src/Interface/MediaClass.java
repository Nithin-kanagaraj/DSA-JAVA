package Interface;

public class MediaClass implements Media{

	@Override
	public void start() {
		System.out.print("Media starts");
		
	}

	@Override
	public void stop() {
		System.out.print("Media stops");
		
	}

}
