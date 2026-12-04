package library.com.pk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.entity.ReturnBookInfo;
import library.com.pk.service.ReturnBookInfoService;

@CrossOrigin("*")
@RestController
public class ReturnBookInfoController {

	@Autowired
	ReturnBookInfoService returnService;
	
	@PostMapping("/add-return-book-info")
	public String addNewReturnBookInfo(@RequestBody ReturnBookInfo info) {
		String validation = returnService.addReturnBookInfo(info);
		return validation;
	}
	
	@GetMapping("/return-all-return-book-info-by-userid/{userId}")
	public List<ReturnBookInfo> getAllReturnBookInfoById(@PathVariable Long userId){
		List<ReturnBookInfo> list = returnService.getByUserId(userId);
		return list;
	}
	
	@GetMapping("/get-all-return-book-info")
	public List<ReturnBookInfo> allReturnBookInfo(){
		return returnService.getAllReturnBookInfo();
	}
	
	@GetMapping("/return/{no}")
	public int squre(@PathVariable int no) {
		return no*no;
	}
}
