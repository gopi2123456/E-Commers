package com.codegnan.service;

import com.codegnan.userdao.UserDao;
import com.codegnan.userdao.UserDaoImpl;
import com.codegnan.userdto.UserDto;

public class UserServiceImpl implements UserService{
UserDao dao=new UserDaoImpl();
	@Override
	public int registerUser(UserDto user) {
		// TODO Auto-generated method stub
		return dao.register(user);
	}

	@Override
	public UserDto loginUser(String email, String password) {
		// TODO Auto-generated method stub
		return dao.login(email, password);
	}

	@Override
	public boolean existsByEmailUser(String email) {
		// TODO Auto-generated method stub
		return dao.existsByEmail(email);
	}

}
