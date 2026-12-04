package library.com.pk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.entity.Book;
import library.com.pk.service.BookService;

@CrossOrigin("*")
@RestController
public class BookController {
	int bookIdLatest;
	@Autowired
	BookService bookService;
	
	@PostMapping("/add-new-book")
	public String addNewBookInfo(@RequestBody Book book) {
		String returnStatus = bookService.addNewBook(book);
		System.out.println("Your Book New Info :"+book);
		return returnStatus;
	}
	
	@GetMapping("/all-register-book-list")
	public List<Book> allBookList(){
		List<Book>  bookList = bookService.allBooks();
		return bookList;
	}	
	
	@GetMapping("/book-info-by-id/{bookId}")
	public Book getRegisterBookById(@PathVariable int bookId) {
		bookIdLatest = bookId;
		Book book = bookService.getBookInfoById(bookId);
		return book;
	}
	
	@PostMapping("/update-register-book-info")
	public String updateBookInfo(@RequestBody Book book) {
		book.setBookId(bookIdLatest);
		return bookService.updateBookInfo(book);
	}
	
	@GetMapping("/book-all-author-name")
	public List<String> allAuthorName(){
		return bookService.allAuthorName();
	}
	@GetMapping("/book-by-book-name/{bookName}")
	public List<Book> bookInfoByBookName(@PathVariable String bookName){
		System.err.println("Get By Book Name :"+bookName);
		List<Book> bookInfo = bookService.getBookInfoByBookName(bookName);
		return bookInfo;
	}
	@GetMapping("/book-by-author-name/{bookAuthor}")
	public List<Book> bookInfoByAuthorName(@PathVariable String bookAuthor){
		List<Book> bookInfo = bookService.getBookInfoByAuthorName(bookAuthor);
		return bookInfo;
	}
	@PostMapping("/update-book-status-by-id")
	public String updateBookStatusById(@RequestBody Book book) {
		String result = bookService.updateBookStatusById(book.getBookId(),"UNAVAILABLE");
		System.err.println("book status method call work"+book);
		return result;
	}
	@GetMapping("/delete-book-by-id/{bookId}")
	public String deleteBookById(@PathVariable int bookId) {
		bookService.deleteBookById(bookId);
		return "redirect:/all-register-book-list";
	}
}
