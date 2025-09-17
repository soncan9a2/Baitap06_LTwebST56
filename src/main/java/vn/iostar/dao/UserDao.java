package vn.iostar.dao;

import java.util.List;

import vn.iostar.entity.User;

public interface UserDao {
	int count();
	List<User> findByUsername(String username);
	List<User> findByEmail(String email);
	List<User> findAll(int page, int pagesize);
	List<User> findAll();
	User findById(int userId);
	User findByUsernameAndPassword(String username, String password);
	void delete(int userId) throws Exception;
	void update(User user);
	void insert(User user);
}
