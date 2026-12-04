package library.com.pk.dao;


import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import library.com.pk.entity.Book;

@Repository
public interface BookDao extends JpaRepository<Book, Integer>{
	//programmer write the custom query
	@Query(value="SELECT book_author FROM book_details", nativeQuery = true)
	List<String> findAllBookAuthor();
	
	List<Book> findByBookName(String bookName);
	List<Book> findByBookAuthor(String bookAuthor);
	
   /*it is the update custom query concept below*/
   @Modifying
   @Transactional
   @Query(value = "UPDATE book_details SET book_status = :bookStatus WHERE book_id = :bookId", nativeQuery = true)
   int updateBookStatusNativeById(@Param("bookStatus") String bookStatus, @Param("bookId") Integer bookId);
}
