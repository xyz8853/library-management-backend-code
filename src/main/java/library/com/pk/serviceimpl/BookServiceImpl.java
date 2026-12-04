package library.com.pk.serviceimpl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.BookDao;
import library.com.pk.entity.Book;
import library.com.pk.service.BookService;


@Service
public class BookServiceImpl implements BookService{

	@Autowired
	BookDao bookDao;
	
	@Override
	public String addNewBook(Book book) {
		book.setBookName(book.getBookName().toUpperCase());
		book.setBookAuthor(book.getBookAuthor().toUpperCase());
		book.setBookStatus(book.getBookStatus().toUpperCase());
		book.setBookTitle(book.getBookTitle().toUpperCase());
		book.setBookSubject(book.getBookSubject().toUpperCase());
		Book opt = bookDao.save(book);
		if(opt!=null)
			return "Book Successfully Stored";
		else 
			return "Book Not Stored";
	}

	@Override
	public String deleteBookById(int bookId) {
		bookDao.deleteById(bookId);
		try {
		Book book = getBookInfoById(bookId);
		if(book==null)
			return "Book Successfully deleted";
		}catch(NullPointerException e) {
			System.out.println(e);
		}
		return "Book Not Deleted";
	}

	@Override
	public String updateBookInfo(Book book) {
		
		book.setBookName(book.getBookName().toUpperCase());
		book.setBookAuthor(book.getBookAuthor().toUpperCase());
		book.setBookStatus(book.getBookStatus().toUpperCase());
		book.setBookTitle(book.getBookTitle().toUpperCase());
		book.setBookSubject(book.getBookSubject().toUpperCase());
		Optional<Book> opt = bookDao.findById(book.getBookId());
		if(!(opt.isEmpty())){
			Book book2 = bookDao.save(book);
			if(book2!=null)
				return "Book Info Successfully Update";
		}
		return "Book Not Update";
	}

	@Override
	public List<Book> allBooks() {
		List<Book> allList = bookDao.findAll();
		return allList;
	}

	@Override
	public Book getBookInfoById(int bookId) {
		try {
			Optional<Book> opt = bookDao.findById(bookId);
			if(!(opt.isEmpty())) {
				return opt.get();
			}
		}catch(NullPointerException e) {
			System.out.println(e);
		}
		return null;
	}

	@Override
	public List<String> allAuthorName() {
		try {
			List<String> allAuthorName = bookDao.findAllBookAuthor();
//			allAuthorName = allAuthorName.stream().sorted().collect(Collectors.toList());
				return allAuthorName;
		}catch(NullPointerException e) {
			System.out.println(e);
		}
		return null;
	}

	@Override
	public List<Book> getBookInfoByAuthorName(String bookAuthor) {
		try {
			List<Book> bookInfo = bookDao.findByBookAuthor(bookAuthor);
			return bookInfo;
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

	@Override
	public List<Book> getBookInfoByBookName(String bookName) {
		try {
			List<Book> bookInfo = bookDao.findByBookName(bookName);
			System.out.println(bookInfo);
			return bookInfo;
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

	@Override
	public String updateBookStatusById(int bookId, String bookStatus) {
		int result = bookDao.updateBookStatusNativeById(bookStatus, bookId);
		if(result==1)
			return "Book Status Successfully Update";
		else
			return "Book Status Not Update";
	}

}
