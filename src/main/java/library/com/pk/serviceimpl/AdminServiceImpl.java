package library.com.pk.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.AdminDao;
import library.com.pk.entity.Admin;
import library.com.pk.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService{

	@Autowired
	AdminDao adminDao;
	
	@Override
	public String addNewAdmin(Admin admin) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deleteAdmin(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateAdminInfo(Admin admin) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Admin> allAdmins() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean checkByPassword(String adminPassword) {
		try {
			Admin admin = adminDao.findByAdminPassword(adminPassword);
			if(admin.getAdminName() != null && admin.getAdminId() !=0)
				return true;
			else
				return false;
		}catch (NullPointerException e) {
			System.err.println(e);
		}
		return false;
	}

}
