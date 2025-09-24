package com.axisnps.serviceTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.axisnps.entity.User;
import com.axisnps.repository.UserRepository;
import com.axisnps.service.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private UserServiceImpl userServiceImpl;

	@Test
	public void testGetUserByName() {

		// Arrange

		User mockUser = new User(1L, "Aditya");

		Mockito.when(userRepository.findByName("Aditya")).thenReturn(mockUser);

		// Act

		User result = userServiceImpl.getUserByName("Aditya");

		// assert

		Assertions.assertEquals("Aditya", result.getName());

		// Verify: ensure repository method was called once
		Mockito.verify(userRepository, Mockito.times(1)).findByName("Aditya");

	}

}
