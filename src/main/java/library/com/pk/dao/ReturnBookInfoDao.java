package library.com.pk.dao;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import library.com.pk.entity.ReturnBookInfo;


@Repository
public interface ReturnBookInfoDao extends JpaRepository<ReturnBookInfo, Long>{
	
	@Query(value="SELECT r FROM return_book_info r WHERE r.user_id = :userId")
	List<ReturnBookInfo> findByUserId(@Param("userId") Long userId);

//	@Query(value="select ")
//	List<ReturnBookInfo> findAllById(Long userId);
	
	
//	@Query("SELECT r FROM ReturnBook r WHERE r.userId = :userId")
//	List<ReturnBook> getReturnBooksByUserId(
//	        @Param("userId") Long userId);
//	   @Modifying
//	   @Transactional
//	   @Query(value = "UPDATE book_details SET book_status = :bookStatus WHERE book_id = :bookId", nativeQuery = true)
//	   int updateBookStatusNativeById(@Param("bookStatus") String bookStatus, @Param("bookId") Integer bookId);
}
