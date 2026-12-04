package library.com.pk.serviceimpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.UserDao;
import library.com.pk.entity.User;
import library.com.pk.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	int userIdNo;
	@Autowired
	UserDao userDao;
	
	@Override
	public boolean checkByPassword(String userPassword) {
		User user = new User();
		try {
			user = userDao.findByUserPassword(userPassword);
			System.out.println(user+"\n find by user password1:");
			userIdNo = user.getUserId();
			System.out.println("Prin The value of User :"+user);
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		if(user.getUserId()!=0 && user.getUserName() != null)
			return true;
		else
			return false;
	}

	@Override
	public String addNewUser(User user) {
		user.setUserAddress(user.getUserAddress().toUpperCase());
		user.setUserName(user.getUserName().toUpperCase());
		user.setUserEmail(user.getUserEmail().toUpperCase());
		user.setUserPassword(user.getUserPassword().toUpperCase());
	
		try {
			User user1 = userDao.save(user);
			if(user1!=null)
				return "User Successfully Stored";
			else
				return "User Not Stored";
		}catch(NullPointerException e) {
			System.out.println(e);
		}
		return null;
	}

	@Override
	public String deleteUserById(int userId) {
		userDao.deleteById(userId);
		return "yes deleted...";
	}

	@Override
	public String updateUserInfo(User user) {
		user.setUserAddress(user.getUserAddress().toUpperCase());
		user.setUserName(user.getUserName().toUpperCase());
		user.setUserEmail(user.getUserEmail().toUpperCase());
		user.setUserPassword(user.getUserPassword().toUpperCase());
		Optional<User> opt = userDao.findById(user.getUserId());
		if(!(opt.isEmpty())){
			User user2  = userDao.save(user);
			if(user2 != null)
				return "User Information Successfully Update";
		}
		return "User Information Not Update";
	}

	@Override
	public List<User> allUsers() {
		List<User> allUser = userDao.findAll();
		return allUser;
	}

	@Override
	public User getUserInfoById(int userId) {
		System.err.println("Your User Value Is:"+userId);
		try {
			Optional<User>  opt = userDao.findById(userId);
			return (User)(opt.get());
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

	@Override
	public List<User> getUserInfoByGender(String userGender) {
		try {
			List<User> userInfo = userDao.findByUserGender(userGender);
			return userInfo;
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

	@Override
	public List<User> getUserInfoByName(String userName) {
		try {
			List<User> userInfo = userDao.findByUserName(userName);
			return userInfo;
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

	@Override
	public User getByUserPassword(String userPassword) {
		try {
				User user = userDao.findByUserPassword(userPassword);
				System.out.println(user+"\nBy User Password2:");
				userIdNo = user.getUserId();
				return user;
		}catch(NullPointerException e) {
				System.err.println(e);
		}
		return null;
	}

	@Override
	public int getUserIdNo() {
		return userIdNo;
	}
}
