package library.com.pk.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import library.com.pk.entity.User;

public interface UserDao extends JpaRepository<User, Integer>{
	
	User findByUserPassword(String password);
	
	List<User> findByUserName(String userName);
	List<User> findByUserGender(String userGender);
}
