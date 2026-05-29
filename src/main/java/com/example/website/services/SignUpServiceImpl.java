package com.example.website.services;

import com.example.website.dto.SignUpDto;
import com.example.website.models.User;
import com.example.website.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SignUpServiceImpl implements SignUpService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void signUp(SignUpDto signUpDto) {
        User user = new User();
        user.setFirstname(signUpDto.getFirstname());
        user.setLastname(signUpDto.getLastname());
        user.setEmail(signUpDto.getEmail());
        user.setHashPassword(passwordEncoder.encode(signUpDto.getPassword()));
        user.setRole(User.Role.USER);
        
        userRepository.save(user);
    }
}
