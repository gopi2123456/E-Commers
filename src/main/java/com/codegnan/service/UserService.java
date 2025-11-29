package com.codegnan.service;

import com.codegnan.userdto.UserDto;

public interface UserService {
	int registerUser(UserDto user);

    UserDto loginUser(String email, String password);

    boolean existsByEmailUser(String email);

}
