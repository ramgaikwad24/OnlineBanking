package com.axisnps.service;

import com.axisnps.entity.User;

public interface UserService {

	User getUserByName(String name);

	User createUser(User user);

}
