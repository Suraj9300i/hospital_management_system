package com.surajprojects.hospital_management_system.service;

import com.surajprojects.hospital_management_system.dto.UserRequestDto;
import com.surajprojects.hospital_management_system.dto.UserResponseDto;
import com.surajprojects.hospital_management_system.entity.UserEntity;
import com.surajprojects.hospital_management_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplementation implements UserService{

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public UserServiceImplementation(UserRepository userRepository, ModelMapper modelMapper){
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public UserResponseDto addUser(UserRequestDto user){
        System.out.println("service -> add user");
        UserEntity userEntity = modelMapper.map(user, UserEntity.class);
        UserEntity savedUser = userRepository.save(userEntity);
        System.out.println("controller -> saved user in db");
        return modelMapper.map(savedUser, UserResponseDto.class);
    }

    @Override
    public void updateUser(){

    }

    @Override
    public void deleteUser(){

    }

    @Override
    public void getUser(){

    }
}
