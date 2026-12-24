package Interface;

public class Main {

	public static void main(String[] args) {
		Car car = new Car();
		car.start();
		car.newEngine(new ElectricEngine());
		car.start();
		
		

	}

}
