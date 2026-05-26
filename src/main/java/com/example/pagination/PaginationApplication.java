package com.example.pagination;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Pageable;

@SpringBootApplication
public class PaginationApplication implements CommandLineRunner {
	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(PaginationApplication.class, args);
	}

	@Override
	@Transactional
	public void run(String... args) throws Exception {
		System.out.println("=====================");
		Pageable firstPage = Pageable.ofSize(3);
		userRepository.findAll(firstPage).get().forEach(System.out::println);
		System.out.println("=====================");
		Pageable secondPage = firstPage.next();
		userRepository.findAll(secondPage).get().forEach(System.out::println);
		System.out.println("=====================");
		Pageable thirdPage = secondPage.next();
		userRepository.findAll(thirdPage).get().forEach(System.out::println);
	}
}
