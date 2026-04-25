package com.apidemo.apidemo.service;

import com.apidemo.apidemo.dto.APIResponse;
import com.apidemo.apidemo.dto.UserDto;
import com.apidemo.apidemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;


    public APIResponse<String> register(UserDto userDto){

        APIResponse<String> response = new APIResponse<>();

        if(userRepository.existsByUsername(userDto.getUsername())){
            response.setMessage("Registration failed");
            response.setStatus(500);
            response.setData(" user already exits");
            return response;
        }
        if(userRepository.existsByEmail(userDto.getEmail())){
            response.setMessage("Registration failed");
            response.setStatus(500);
            response.setData(" user email is already exits");
            return response;
        }
    }
}
