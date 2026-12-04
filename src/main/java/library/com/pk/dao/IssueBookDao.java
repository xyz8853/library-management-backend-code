package library.com.pk.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import library.com.pk.entity.IssueBook;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface IssueBookDao extends JpaRepository<IssueBook, Integer>{

		@Query(value="SELECT * FROM issue_book_details where issue_user_id = :issueUserId AND issue_status = :issueStatus", nativeQuery=true)
		public List<IssueBook> findByIssueUserIdAndIssueStatus(@Param("issueUserId") int issueUserId, @Param("issueStatus") String issueStatus);
		

//		public List<IssueBook> findByIssueUserIdAndIssueReturnStatus(@Param("issueUserId") String issueUserId, @Param("issueStatus") String issueStats);
}
