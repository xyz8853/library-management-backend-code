package library.com.pk.service;

import java.util.List;

import library.com.pk.entity.Book;

public interface BookService {


	List<Book> getBookInfoByAuthorName(String bookAuthor);
	List<Book> getBookInfoByBookName(String bookName);
	Book getBookInfoById(int bookId);
	String addNewBook(Book book);
	String deleteBookById(int bookId);
	String updateBookInfo(Book book);
	List<Book> allBooks();
	List<String> allAuthorName();
	String updateBookStatusById(int bookId, String bookStatus);
}
