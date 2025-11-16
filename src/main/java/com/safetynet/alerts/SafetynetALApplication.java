package com.safetynet.alerts;

/**
 * Point d'entrée principal de l'application SafetyNet Alerts.
 * @author Alexis Loire
 * @version 1.0
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SafetynetALApplication {

	public static void main(String[] args) {
		SpringApplication.run(SafetynetALApplication.class, args);
		System.out.println("Bienvenue à SafetyNet | Loire Alexis ! ");
	}

}
