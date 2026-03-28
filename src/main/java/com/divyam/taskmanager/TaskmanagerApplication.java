package com.divyam.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Task Manager Spring Boot application.
 *
 * This class bootstraps the Spring context, enables
 * component scanning, auto-configuration, and starts
 * the embedded Tomcat server.
 */
@SpringBootApplication
public class TaskmanagerApplication {

	/**
	 * Starts the Spring Boot application.
	 *
	 * @param args command-line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(TaskmanagerApplication.class, args);
	}
}