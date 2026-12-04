package library.com.pk.service;

import java.util.List;

import library.com.pk.entity.Admin;

public interface AdminService {

	
	boolean checkByPassword(String adminPassword);
	String addNewAdmin(Admin admin);
	String deleteAdmin(int id);
	String updateAdminInfo(Admin admin);
	List<Admin> allAdmins();
}
