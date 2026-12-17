package com.example.meu_dia_brumado;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MeuDiaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MeuDiaApplication.class, args);
	}

}
