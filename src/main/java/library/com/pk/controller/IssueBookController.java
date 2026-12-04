package library.com.pk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.entity.IssueBook;
import library.com.pk.entity.User;
import library.com.pk.service.IssueBookService;
import library.com.pk.service.UserService;

@CrossOrigin("*")
@RestController
public class IssueBookController {

	@Autowired
	UserService userService;
	@Autowired
	IssueBookService issueService;
	
	@PostMapping("/add-issue-book-info")
	public String addIssueBookInfo(@RequestBody IssueBook issueBook) {
		String result = issueService.addIssueBookInfoDetails(issueBook);
		return result;
	}
	@GetMapping("/retrieve-all-issue-book-info")
	public List<IssueBook> allIssueBookInfo(){
		List<IssueBook> allInfo = issueService.allIssueBookInfo();
		return allInfo;
	}
	@PostMapping("/update-issue-book-info")
	public String updateIssueBookInfo(@RequestBody IssueBook issueBook) {
		String result = issueService.updateIssueBookInfo(issueBook);
		return result;
	}
	
	@GetMapping("/delete-register-issue-book-info/{issueIdNo}")
	public String deleteIssueBookInfo(@PathVariable int issueIdNo) {
		String result = issueService.deleteIssueBookById(issueIdNo);
		return result;
	}
	@GetMapping("/issue-book-info-by-ref-id/{issueIdNo}")
	public IssueBook getIssueBookInfoById(@PathVariable int issueIdNo) {
		IssueBook issueBook = issueService.getByIdIssueBookInfo(issueIdNo);
		return issueBook;
	}
	
	@GetMapping("/user-issue-book-all-info-by-user-id-and-book-status")
	public List<IssueBook> userIssueBookAllInfo(){
		int userIdNo = userService.getUserIdNo();
		String bookStatus="ISSUE";
		List<IssueBook> allIssueBook = issueService.getByIssueUserIdAndBookStatus(userIdNo, bookStatus);	
		System.out.println("yes....issue...book.."+userIdNo);
		System.out.println(allIssueBook);
		return allIssueBook;
	}
	
	
	@GetMapping("/user-all-return-book-info")
	public List<IssueBook> userAllReturnBookInfo(){
		 int userIdNo = userService.getUserIdNo();
		String bookStatus = "RETURNED";
		List<IssueBook> allReturnedBook = issueService.getByIdNameIssuedBookReturnStatus(userIdNo, bookStatus);
		System.out.println("yes....return...book..");
		return allReturnedBook;
	}
}
