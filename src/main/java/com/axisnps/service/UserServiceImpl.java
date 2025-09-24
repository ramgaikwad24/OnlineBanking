package com.axisnps.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.axisnps.entity.User;
import com.axisnps.repository.UserRepository;

@Service
public class UserServiceImpl  implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public User getUserByName(String name) {
		User userByName= userRepository.findByName(name);

		return userByName;
	}

	@Override
	public User createUser(User user) {
		User usersaved = userRepository.save(user);

		return usersaved;
	}

	
}
