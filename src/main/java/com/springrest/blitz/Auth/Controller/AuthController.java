package com.springrest.blitz.Auth.Controller;

import com.springrest.blitz.Auth.DTO.LoginRequest;
import com.springrest.blitz.Auth.Service.AuthService;
import com.springrest.blitz.User.Model.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    AuthService authService;


    AuthenticationManager authenticationManager;

    AuthController(AuthService authService ,AuthenticationManager authenticationManager) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
    }
    @PostMapping("/register")
    public User Register(@RequestBody User user){
        return authService.Register(user);
    }

    @PostMapping("/login")
    public String Login(@RequestBody LoginRequest request){
        return authService.verify(request);
    }

    @GetMapping("/test")
    public String test(Authentication auth) { // org.springframework.security.core.Authentication
            return "Hello " + auth.getName();
    }
}
