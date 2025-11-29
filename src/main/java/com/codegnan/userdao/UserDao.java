package com.codegnan.userdao;

import com.codegnan.userdto.UserDto;

public interface UserDao {
	int register(UserDto user);

    UserDto login(String email, String password);

    boolean existsByEmail(String email);
    
    int update(UserDto user);          // For profile update

    int delete(int id);                // If needed to delete user

    UserDto findById(int id);

}
