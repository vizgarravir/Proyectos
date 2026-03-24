package ar.edu.unlar.programacion3.primerproyectoo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class PrimerproyectooApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrimerproyectooApplication.class, args);
	}
@GetMapping("/hola")
public String hola() {
    return "Hola mundooo no se que estoy haciendoo";
  }
}

