package com.springrest.blitz.Auth.Service;

import com.springrest.blitz.Auth.DTO.LoginRequest;
import com.springrest.blitz.User.Model.Role;
import com.springrest.blitz.User.Repository.UserRepository;
import com.springrest.blitz.User.Model.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    UserRepository userRepository;

    AuthenticationManager authenticationManager;

    JWTService jwtService;
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public AuthService(UserRepository userRepository,AuthenticationManager authenticationManager,JWTService jwtService) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }
    public User Register(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    public String verify(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(),request.password()));
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(request.username());
        }
        return "failed";
    }
}
