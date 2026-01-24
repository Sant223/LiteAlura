package com.santi.LiteAlura.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteAluraApplication implements CommandLineRunner {

    private Menu menu = new Menu();
	public static void main(String[] args) {
		SpringApplication.run(LiteAluraApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        menu.showMenu();
    }
}
