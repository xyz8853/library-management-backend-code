package library.com.pk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.dao.IssueBookDao;
import library.com.pk.entity.IssueBook;
import library.com.pk.entity.User;
import library.com.pk.service.IssueBookService;
import library.com.pk.service.UserService;

@CrossOrigin("*")
@RestController
public class UserController {
	int registerUser;
	@Autowired
	UserService userService;
	@Autowired
	IssueBookService issueBookService;
	
	@PostMapping("/add-new-user")
	public String addNewUserInfo(@RequestBody User user) {
		String returnStatus = userService.addNewUser(user);
		return returnStatus;
	}
	
	@GetMapping("/all-register-user-list")
	public List<User> allUserList(){
		List<User> allUserList = userService.allUsers();
		return allUserList;
	}
	
	@PostMapping("/user-login/{userPassword}")
	public boolean userLogin(@PathVariable String userPassword) {
		this.registerUser = userService.getByUserPassword(userPassword).getUserId();
		boolean result = userService.checkByPassword(userPassword); 
		System.err.println("calling successfully"+userPassword);
		if(result)
			return true;
		else 
			return false;
	}
	
	@GetMapping("/user-info-by-id/{userId}")
	public User findById(@PathVariable int userId) {
		registerUser = userId;
		User user = userService.getUserInfoById(userId);
		return user;
	}
	@PostMapping("/update-register-user-info")
	public String updateUserInfo(@RequestBody User user) {
		String status = userService.updateUserInfo(user);
		return status;
	}
	
	@GetMapping("/user-by-user-name/{userName}")
	public List<User> userInfoByUserName(@PathVariable String userName){
		List<User> userInfo = userService.getUserInfoByName(userName);
		return userInfo;
	}
	@GetMapping("/user-by-user-gender/{userGender}")
	public List<User> userInfoByUserGender(@PathVariable String userGender){
		List<User> userInfo = userService.getUserInfoByGender(userGender);
		return userInfo;
	}
	
	@GetMapping("/delete-user-by-id/{userId}")
	public String deleteUserInfoById(@PathVariable int userId) {
		userService.deleteUserById(userId);
		return "redirect:/all-register-user-list";
	}
	
	@GetMapping("/take-info-by-user-id-and-issue-book-status")
	public List<IssueBook> allIssueBookInfoByUserId(){
		List<IssueBook> allInfo = issueBookService.getByIssueUserIdAndBookStatus(registerUser, "ISSUE");
		return allInfo;
	}
	
	@GetMapping("/take-return-issue-book-info")
	public List<IssueBook> allReturnIssueBookBYUserId(){
		List<IssueBook> allInfo = issueBookService.getByIdNameIssuedBookReturnStatus(registerUser, "RETURN");
		return allInfo;	
	}
//	@GetMapping("/user-login/{userPassword}")
//	public boolean userLogin(@PathVariable String userPassword) {
//		
//		boolean result = userService.checkByPassword(userPassword); 
//		System.err.println("calling successfully"+userPassword);
//		if(result == true)
//			return true;
//		else 
//			return false;
//	}
	
}
