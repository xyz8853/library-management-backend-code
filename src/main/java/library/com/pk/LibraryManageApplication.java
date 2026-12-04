package library.com.pk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryManageApplication {
	public static void main(String[] args) {
		SpringApplication.run(LibraryManageApplication.class, args);
		System.err.println("spring boot started....");
	}
}
