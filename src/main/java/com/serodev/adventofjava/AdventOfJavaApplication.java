package com.serodev.adventofjava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.shell.core.command.annotation.EnableCommand;

@SpringBootApplication
@EnableCommand()
public class AdventOfJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdventOfJavaApplication.class, args);
	}

}
