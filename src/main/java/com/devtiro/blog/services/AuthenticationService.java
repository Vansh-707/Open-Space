package com.devtiro.blog.services;

import org.springframework.security.core.userdetails.UserDetails;

public interface AuthenticationService {
    UserDetails authenticate(String email, String password); // to authenticate user
    String generateToken(UserDetails userDetails); // to generate the JWT token
    UserDetails validateToken(String token); //to validate jwt token
}
