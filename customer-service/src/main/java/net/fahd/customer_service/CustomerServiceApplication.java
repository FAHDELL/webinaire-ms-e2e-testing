package net.fahd.customer_service;

import net.fahd.customer_service.entities.Customer;
import net.fahd.customer_service.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	@Profile("!test")
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
		return args -> {
			customerRepository.save(Customer.builder()
							.firstName("Fahd")
							.lastName("Ellahia")
							.email("fahd@gmail.com")
					.build());
			customerRepository.save(Customer.builder()
					.firstName("Kamal")
					.lastName("Ellahia")
					.email("kamal@gmail.com")
					.build());
			customerRepository.save(Customer.builder()
					.firstName("Noura")
					.lastName("Ellahia")
					.email("noura@gmail.com")
					.build());
		};
	}

}
