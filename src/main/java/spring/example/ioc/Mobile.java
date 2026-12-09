package spring.example.ioc;


import org.springframework.stereotype.Component;

@Component
public class Mobile {
	
	private final Airtel airtel;
	private final Jio jio;
	
	public Mobile(Airtel airtel, Jio jio) {
		this.airtel = airtel;
		this.jio = jio;
	}
	public void useSim() {
		airtel.calling();
		jio.data();
	}
}
