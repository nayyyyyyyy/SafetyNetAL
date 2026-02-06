package com.alexis.safetynet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.alexis.safetynet.util.DataReaderUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class SafetyNetApplication {

	public static void main(String[] args) throws IOException {
		ObjectMapper objectMapper = new ObjectMapper();
		DataReaderUtil reader = new DataReaderUtil(objectMapper);

		reader.getAllPersons()
						.forEach(System.out::println);

		reader.getAllFireStations()
				.forEach(System.out::println);

		reader.getAllMedicalRecords()
				.forEach(System.out::println);

		SpringApplication.run(SafetyNetApplication.class, args);
	}
}
