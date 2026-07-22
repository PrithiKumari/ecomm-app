package com.ecomm.user.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecomm.user.dto.UserDto;
import com.ecomm.user.entity.User;
import com.ecomm.user.exception.UserException;
import com.ecomm.user.repository.UserRepository;
import com.ecomm.user.request.RegisterRequest;
import com.ecomm.user.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository urepo;
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public UserDto register(RegisterRequest request) {
		User alreadyExists=urepo.findByEmail(request.getEmail()).orElse(null);
		if(alreadyExists!=null) {
			throw new UserException("User already exists!", HttpStatus.BAD_REQUEST);
		}
		User u=mapper.map(request, User.class);
		u=urepo.save(u);
		 UserDto dto=mapper.map(u, UserDto.class);
		return dto;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUserById(Integer userId) {
		// TODO Auto-generated method stub

	}

}
