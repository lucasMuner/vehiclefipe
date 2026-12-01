package br.com.lucasmuner.vehiclefipe;

import br.com.lucasmuner.vehiclefipe.controller.MainController;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VehiclefipeApplication implements CommandLineRunner {

	private final MainController controller;

	public VehiclefipeApplication(MainController controller) {
		this.controller = controller;
	}

	static void main(String[] args) {
		SpringApplication.run(VehiclefipeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		controller.executeApp();
	}
}
