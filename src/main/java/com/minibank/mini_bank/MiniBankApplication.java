package com.minibank.mini_bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MiniBankApplication {

	public static void main(String[] args) {

		SpringApplication.run(MiniBankApplication.class, args);
	}

}

//POST /transfers    { "fromId": 1, "toId": 2, "amount": 200 }
