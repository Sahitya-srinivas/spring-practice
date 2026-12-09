package spring.dependency.injector;

public class Vehicle {

	private Engine engine;

	public Vehicle() {
	}

	public Vehicle(Engine engine) {
		this.engine = engine;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	public void run() {
		System.out.println("Vehicle is moving");
		engine.start();
	}

}
