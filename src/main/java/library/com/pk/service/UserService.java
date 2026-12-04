package library.com.pk.service;

import java.util.List;

import library.com.pk.entity.User;

public interface UserService {
	
	List<User> getUserInfoByGender(String userGender);
	List<User> getUserInfoByName(String userName);
	User getUserInfoById(int UserId);
	String addNewUser(User user);
	String deleteUserById(int userId);
	String updateUserInfo(User user);
	int getUserIdNo();
	List<User> allUsers();
	public boolean checkByPassword(String userPassword);
	User getByUserPassword(String userPassword);
}
