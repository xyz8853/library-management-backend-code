package library.com.pk.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.entity.Book;


@CrossOrigin("*")
@RestController
public class HomeController {
	
	List<Book> bookList = new ArrayList<>();

	@GetMapping("/name/{name}")
	public String name(@PathVariable String name) {
		return "<h1>Welcome <strong style='color:tomato;'>"+name+"</strong> to my web-development</h1>";
	}
	
	@GetMapping("/even-odd/{no}")
	public String evenOdd(@PathVariable int no) {
		if(no%2==0)
			return "Even";
		else
			return "Odd";
	}
	@GetMapping("/sqr/{no}")
	public int square(@PathVariable int no) {
		return no*no;
	}
	
	
}
