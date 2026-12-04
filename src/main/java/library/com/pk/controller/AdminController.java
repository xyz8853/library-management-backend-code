package library.com.pk.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.service.AdminService;

@CrossOrigin("*")
@RestController
public class AdminController {

	@Autowired
	AdminService adminService;
	
	@PostMapping("/admin-login/{adminPassword}")
	public boolean adminLoginPage(@PathVariable String adminPassword) {
		boolean result = adminService.checkByPassword(adminPassword);
		System.out.println("Your Admin Password:"+adminPassword);
		if(result==true)
			return true;
		else
			return false;
	}
}
