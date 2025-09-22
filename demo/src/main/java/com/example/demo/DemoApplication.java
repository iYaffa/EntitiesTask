package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.repositories.ClockDataRepository;
import com.example.demo.repositories.ClockSymbolRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

	}

	@Bean
	public CommandLineRunner demo(ClockSymbolRepository repository) {
		return (args) -> {
			System.out.println(repository.findByClockTerminalId(1));
		};
	}

}
