package com.lcwd.user.service.services;

import java.util.List;

import com.lcwd.user.service.entities.User;

public interface UserService {

	// User Operations

	//create

	User saveUser(User user);

	//get all user

	List<User> getAllUsers();

	// get single user of given id
	User getUser(String userId);

}
