package com.santi.LiteAlura;
import com.santi.LiteAlura.main.Menu;
import com.santi.LiteAlura.repository.AuthorRepository;
import com.santi.LiteAlura.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class LiteAluraApplication implements CommandLineRunner {
    //Inyeccion de dependencias
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

	public static void main(String[] args) {
		SpringApplication.run(LiteAluraApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Menu menu = new Menu(bookRepository,authorRepository);
        menu.showMenu();
    }
}
